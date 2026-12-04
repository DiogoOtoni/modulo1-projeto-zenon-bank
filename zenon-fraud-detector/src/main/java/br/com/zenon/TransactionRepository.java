package br.com.zenon;

import java.util.Optional;

public interface TransactionRepository {
    Optional<Transaction> findByClientName(String name);
    void save(Transaction transaction);
}
