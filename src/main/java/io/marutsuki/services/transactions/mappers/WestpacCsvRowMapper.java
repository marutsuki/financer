package io.marutsuki.services.transactions.mappers;

import io.marutsuki.config.CsvSchemaConfigProducer;
import io.marutsuki.repositories.model.Transaction;

public final class WestpacCsvRowMapper implements TransactionMapper<CsvSchemaConfigProducer.WestpacCsvRow> {
    public Transaction map(CsvSchemaConfigProducer.WestpacCsvRow row) {
        // This looks like JS hahaha
        var t = new Transaction();
        t.account = String.valueOf(row.backAccount());
        t.date = row.date();
        t.narrative = row.narrative();
        t.debitAmount = row.debitAmount();
        t.creditAmount = row.creditAmount();
        t.category = row.categories();

        return t;
    }
}
