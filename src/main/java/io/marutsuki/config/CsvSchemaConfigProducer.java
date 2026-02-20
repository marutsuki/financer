package io.marutsuki.config;

import io.marutsuki.api.exceptions.MarutsukiException;
import io.marutsuki.config.qualifiers.Westpac;
import jakarta.ws.rs.Produces;

import java.text.MessageFormat;
import java.time.Instant;
import java.util.Date;
import java.util.Map;

public final class CsvSchemaConfigProducer {

    @Westpac
    @Produces
    public CsvSchemaConfig westpac() {
        return new CsvSchemaConfig(
                Map.of(
                        // What's the point of all the `BehaviourOnError.DEFAULT`s. Kinda overengineered this part ngl.
                        "Bank Account", col(SupportedType.NUMBER, BehaviourOnError.DEFAULT, BehaviourOnError.DEFAULT),
                        "Date", col(SupportedType.DATE, BehaviourOnError.DEFAULT, BehaviourOnError.DEFAULT),
                        "Narrative", col(SupportedType.STRING, BehaviourOnError.DEFAULT, BehaviourOnError.DEFAULT),
                        "Debit Amount", col(SupportedType.NUMBER, BehaviourOnError.DEFAULT, BehaviourOnError.DEFAULT),
                        "Credit Amount", col(SupportedType.NUMBER, BehaviourOnError.DEFAULT, BehaviourOnError.DEFAULT),
                        "Balance", col(SupportedType.NUMBER, BehaviourOnError.DEFAULT, BehaviourOnError.DEFAULT),
                        "Categories", col(SupportedType.STRING, BehaviourOnError.DEFAULT, BehaviourOnError.DEFAULT),
                        "Serial", col(SupportedType.NUMBER, BehaviourOnError.SKIP, BehaviourOnError.DEFAULT)
                )
        );
    }

    public record CsvSchemaConfig(Map<String, CsvSchemaColumn> columns) { }

    public record CsvSchemaColumn(SupportedType type,
                           BehaviourOnError behaviourOnMissingHeader,
                           BehaviourOnError behaviourOnMissingData) { }

    /**
     * To simplify the verbosity of the calling code.
     */
    private static CsvSchemaColumn col(SupportedType type, BehaviourOnError bomh, BehaviourOnError bomd) {
        return new CsvSchemaColumn(type, bomh, bomd);
    }

    public enum BehaviourOnError {
        ABORT,
        SKIP,
        DEFAULT,
    }

    public enum SupportedType {
        STRING(String.class, ""),
        NUMBER(Double.class, 0d),
        DATE(Date.class, Date.from(Instant.EPOCH));

        private final Class<?> type;
        private final Object defaultValue;

        SupportedType(Class<?> type, Object defaultValue) {
            this.type = type;
            this.defaultValue = defaultValue;

            if (!this.type.isInstance(this.defaultValue)) {
                throw new MarutsukiException(
                        MessageFormat.format("Default value for {0}: {1} is not assignable to {2}",
                                this.name(),
                                this.defaultValue,
                                this.type.getName()
                        )
                );
            }
        }
    }
}
