package io.marutsuki.repositories;

import io.marutsuki.repositories.model.Transaction;
import io.quarkus.hibernate.orm.panache.PanacheRepository;

import java.time.LocalDate;
import java.util.List;

public final class TransactionRepository implements PanacheRepository<Transaction> {

    public List<Transaction> findByYearMonth(int year, int month) {
        LocalDate start = LocalDate.of(year, month, 1);
        LocalDate end = start.plusMonths(1).minusDays(1);

        return list("date >= ?1 and date <= ?2", start, end);
    }
}
