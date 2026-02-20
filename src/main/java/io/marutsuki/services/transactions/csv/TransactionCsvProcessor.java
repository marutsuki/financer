package io.marutsuki.services.transactions.csv;

import com.opencsv.CSVReader;
import io.marutsuki.api.exceptions.MarutsukiException;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Singleton;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

@Singleton
public final class TransactionCsvProcessor {
    public void process(Path filePath) {
        try (CSVReader reader = new CSVReader(Files.newBufferedReader(filePath))) {

        } catch (IOException e) {
            throw new MarutsukiException("CSV File could not be found", e);
        }
    }
}
