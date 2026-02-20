package io.marutsuki.config;

import com.opencsv.bean.CsvBindByName;
import com.opencsv.bean.CsvToBeanBuilder;
import io.marutsuki.api.exceptions.MarutsukiException;
import io.marutsuki.config.qualifiers.Westpac;
import io.marutsuki.repositories.model.Transaction;
import io.marutsuki.services.transactions.mappers.TransactionMapper;
import io.marutsuki.services.transactions.mappers.WestpacCsvRowMapper;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import jakarta.ws.rs.Produces;

import java.io.Reader;
import java.text.MessageFormat;
import java.time.Instant;
import java.util.Date;
import java.util.stream.Stream;

@Singleton
public final class CsvSchemaConfigProducer {

    @Inject
    private Instance<CsvSchemaConfig<? extends CsvRowSchema>> schemaQualifiers;

    public CsvSchemaConfig<? extends CsvRowSchema> forSchema(Schema schema) {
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
    public CsvSchemaConfig<WestpacCsvRow> westpac() {
        return new CsvSchemaConfig<>(WestpacCsvRow.class, new WestpacCsvRowMapper());
    }

    // Okay, this isn't really a "config" anymore, I probably should rename and move this thing elsewhere ;/
    public record CsvSchemaConfig<T extends CsvRowSchema>(Class<T> csvSchema, TransactionMapper<T> mapper) {
        public Stream<Transaction> parse(Reader reader) {
            var cb = new CsvToBeanBuilder<T>(reader)
                    .withType(csvSchema)
                    .build();

            return cb.parse().stream().map(mapper::map);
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
