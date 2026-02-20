package io.marutsuki.services.transactions.mappers;

import io.marutsuki.repositories.model.Transaction;

public interface TransactionMapper<R> {
    Transaction map(R row);
}
