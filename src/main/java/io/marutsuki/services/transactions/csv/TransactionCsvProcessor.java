package io.marutsuki.services.transactions.csv;

import io.marutsuki.config.CsvSchemaConfigProducer;
import io.marutsuki.config.Schema;
import jakarta.inject.Singleton;
import jakarta.transaction.Transactional;
import tools.jackson.dataformat.csv.CsvMapper;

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

    @Transactional
    public void process(Schema schemaIdentifier, Path filePath) {
        var schemaConfig = schemaProducer.forSchema(schemaIdentifier);
        schemaConfig.process(csvMapper, filePath);
    }

}
