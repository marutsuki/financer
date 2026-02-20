package io.marutsuki.services.transactions.csv;

import io.marutsuki.api.exceptions.MarutsukiException;
import io.marutsuki.config.CsvSchemaConfigProducer;
import io.marutsuki.config.Schema;
import io.marutsuki.repositories.model.Transaction;
import jakarta.inject.Singleton;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

@Singleton
public final class TransactionCsvProcessor {

    private final CsvSchemaConfigProducer schemaProducer;

    public TransactionCsvProcessor(CsvSchemaConfigProducer schemaProducer) {
        this.schemaProducer = schemaProducer;
    }

    public void process(Schema schema, Path filePath) {
        var schemaConfig = schemaProducer.forSchema(schema);

        try (var reader = Files.newBufferedReader(filePath)) {
            Transaction.persist(schemaConfig.parse(reader));
        } catch (IOException e) {
            throw new MarutsukiException("CSV File could not be found", e);
        } catch (Throwable e) {
            throw new MarutsukiException("Could not persist file contents to disk", e);
        }
    }

}
