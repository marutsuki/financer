package io.marutsuki.config;

import io.marutsuki.api.exceptions.MarutsukiException;
import io.marutsuki.config.qualifiers.Westpac;
import io.marutsuki.services.transactions.mappers.TransactionMapper;
import io.marutsuki.services.transactions.mappers.WestpacCsvRowMapper;
import io.quarkus.arc.Unremovable;
import jakarta.enterprise.inject.Any;
import jakarta.enterprise.inject.Instance;
import jakarta.enterprise.inject.spi.Bean;
import jakarta.enterprise.inject.spi.BeanManager;
import jakarta.enterprise.inject.spi.CDI;
import jakarta.enterprise.util.TypeLiteral;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import jakarta.ws.rs.Produces;

import java.text.MessageFormat;
import java.util.Date;

@Singleton
public final class CsvSchemaConfigProducer {

    public CsvSchemaConfig<? extends CsvRowSchema> forSchema(Schema schema) {
        try {
            // Could be unsafe depending on usage - maybe get rid of the wildcard, somehow?
            return CDI.current().select(new TypeLiteral<CsvSchemaConfig<?>>() {}, schema.literal()).get();
        } catch (RuntimeException e) {
            throw new MarutsukiException(
                    MessageFormat.format("Could not resolve the CsvSchemaConfig producer for {0}",
                            schema.qualifier().getName()
                    ), e);
        }
    }

    @Westpac
    @Produces
    @Unremovable
    public CsvSchemaConfig<WestpacCsvRow> westpac() {
        return new CsvSchemaConfig<>(WestpacCsvRow.class, new WestpacCsvRowMapper());
    }

    // Okay, this isn't really a "config" anymore, I probably should rename and move this thing elsewhere ;/
    public record CsvSchemaConfig<T extends CsvRowSchema>(Class<T> csvSchema, TransactionMapper<T> mapper) { }

    public interface CsvRowSchema {}

    public record WestpacCsvRow(
            int backAccount,
            Date date,
            String narrative,
            double debitAmount,
            double creditAmount,
            double balance,
            String categories,
            String serial
    ) implements CsvRowSchema {}

}
