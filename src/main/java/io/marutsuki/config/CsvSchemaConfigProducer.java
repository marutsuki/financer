package io.marutsuki.config;

import com.opencsv.bean.CsvBindByName;
import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;
import io.marutsuki.api.exceptions.MarutsukiException;
import io.marutsuki.config.qualifiers.Westpac;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import jakarta.ws.rs.Produces;

import java.io.Reader;
import java.text.MessageFormat;
import java.time.Instant;
import java.util.Date;

@Singleton
public final class CsvSchemaConfigProducer {

    @Inject
    private Instance<CsvSchemaConfig> schemaQualifiers;

    public CsvSchemaConfig forSchema(Schema schema) {
        try {
            return schemaQualifiers.select(schema.literal()).get();
        } catch (RuntimeException e) {
            throw new MarutsukiException(
                    MessageFormat.format("Could not find the CsvSchemaConfig producer for {0}",
                            schema.qualifier().getName()
                    ), e);
        }
    }

    @Westpac
    @Produces
    public CsvSchemaConfig westpac() {
        return new CsvSchemaConfig(WestpacCsvRow.class);
    }

    public record CsvSchemaConfig(Class<? extends CsvRowSchema> csvSchema) {
        public CsvToBean<CsvRowSchema> builder(Reader reader) {
            return new CsvToBeanBuilder<CsvRowSchema>(reader)
                    .withType(csvSchema)
                    .build();
        }
    }

    public interface CsvRowSchema {}

    public record WestpacCsvRow(
            @CsvBindByName(column = "Bank Account")
            int backAccount,

            @CsvBindByName(column = "Date")
            Date date,

            @CsvBindByName(column = "Narrative")
            String narrative,

            @CsvBindByName(column = "Debit Amount")
            double debitAmount,

            @CsvBindByName(column = "Credit Amount")
            double creditAmount,

            @CsvBindByName(column = "Balance")
            double balance,

            @CsvBindByName(column = "Categories")
            String categories,

            @CsvBindByName(column = "Serial")
            String serial
    ) implements CsvRowSchema {}

}
