package io.marutsuki.config;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.marutsuki.api.exceptions.MarutsukiException;
import io.marutsuki.config.qualifiers.Westpac;
import io.marutsuki.repositories.model.Transaction;
import io.marutsuki.services.transactions.mappers.TransactionMapper;
import io.marutsuki.services.transactions.mappers.WestpacCsvRowMapper;
import io.quarkus.arc.Unremovable;
import jakarta.enterprise.inject.spi.CDI;
import jakarta.enterprise.util.TypeLiteral;
import jakarta.inject.Singleton;
import jakarta.ws.rs.Produces;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tools.jackson.dataformat.csv.CsvMapper;
import tools.jackson.dataformat.csv.CsvSchema;

import java.nio.file.Path;
import java.text.MessageFormat;
import java.util.Date;
import java.util.stream.Stream;

@Slf4j
@Singleton
public final class CsvSchemaConfigProducer {

    private static final Logger log = LoggerFactory.getLogger(CsvSchemaConfigProducer.class);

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
    public record CsvSchemaConfig<T extends CsvRowSchema>(Class<T> csvSchema, TransactionMapper<T> mapper) {
        public void process(CsvMapper csvMapper, Path filePath) {
            var schema = CsvSchema.emptySchema().withHeader();

            Stream<Transaction> mapped;

            try (var it = csvMapper.readerFor(csvSchema).with(schema).<T>readValues(filePath)) {
                 mapped = it.readAll().stream().map(mapper::map);
            } catch (Throwable e) {
                log.error("An error occurred trying to map the CSV data to the target schema: {}", csvSchema.getName(), e);
                throw new MarutsukiException("Could not persist file contents to disk", e);
            }
            try {
                Transaction.persist(mapped);
            } catch (Throwable e) {
                log.error("An error occurred trying to persist Transactions to disk", e);
                throw new MarutsukiException("Could not persist file contents to disk", e);
            }
        }
    }

    public interface CsvRowSchema {}

    public record WestpacCsvRow(

            @JsonProperty(value = "Bank Account")
            Integer backAccount,

            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
            @JsonProperty("Date")
            Date date,

            @JsonProperty("Narrative")
            String narrative,

            @JsonProperty(value = "Debit Amount")
            Double debitAmount,

            @JsonProperty(value = "Credit Amount")
            Double creditAmount,

            @JsonProperty(value = "Balance")
            Double balance,

            @JsonProperty("Categories")
            String categories,

            @JsonProperty("Serial")
            String serial

    ) implements CsvRowSchema {

        // I don't like this - this needs to go
        public WestpacCsvRow {
            if (backAccount == null)
                backAccount = 0;

            if (debitAmount == null)
                debitAmount = 0d;

            if (creditAmount == null)
                creditAmount = 0d;

            if (balance == null)
                creditAmount = 0d;
        }
    }

}
