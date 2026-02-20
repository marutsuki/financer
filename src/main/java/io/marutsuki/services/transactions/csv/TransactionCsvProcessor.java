package io.marutsuki.services.transactions.csv;

import io.marutsuki.api.exceptions.MarutsukiException;
import io.marutsuki.config.CsvSchemaConfigProducer;
import io.marutsuki.config.Schema;
import jakarta.inject.Singleton;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

@Singleton
public final class TransactionCsvProcessor {

    private final CsvSchemaConfigProducer schemaProducer;

    public TransactionCsvProcessor(CsvSchemaConfigProducer schemaProducer) {
        this.schemaProducer = schemaProducer;
    }

    public void process(Schema schema, Path filePath) {

        try (var reader = Files.newBufferedReader(filePath)) {
            var schemaConfig = schemaProducer.forSchema(schema);
            var cb = schemaConfig.builder(reader);

            List<CsvSchemaConfigProducer.CsvRowSchema> rows = cb.parse();
        } catch (IOException e) {
            throw new MarutsukiException("CSV File could not be found", e);
        }
    }

}
