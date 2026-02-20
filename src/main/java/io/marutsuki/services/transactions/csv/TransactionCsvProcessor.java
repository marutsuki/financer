package io.marutsuki.services.transactions.csv;

import io.marutsuki.api.exceptions.MarutsukiException;
import io.marutsuki.config.CsvSchemaConfigProducer;
import io.marutsuki.config.Schema;
import io.marutsuki.repositories.model.Transaction;
import jakarta.inject.Singleton;
import tools.jackson.dataformat.csv.CsvMapper;
import tools.jackson.dataformat.csv.CsvSchema;

import java.io.*;
import java.nio.file.Path;

@Singleton
public final class TransactionCsvProcessor {

    private final CsvSchemaConfigProducer schemaProducer;

    private final CsvMapper csvMapper;

    public TransactionCsvProcessor(CsvSchemaConfigProducer schemaProducer, CsvMapper csvMapper) {
        this.schemaProducer = schemaProducer;
        this.csvMapper = csvMapper;
    }

    public void process(Schema schemaIdentifier, Path filePath) {
        var schemaConfig = schemaProducer.forSchema(schemaIdentifier);
        var schemaClass = schemaConfig.csvSchema();
        var schema = CsvSchema.emptySchema().withHeader();

        try (var it = csvMapper.readerFor(schemaClass).with(schema).readValues(filePath)) {
            Transaction.persist(it.readAll());
        } catch (Throwable e) {
            throw new MarutsukiException("Could not persist file contents to disk", e);
        }
    }

}
