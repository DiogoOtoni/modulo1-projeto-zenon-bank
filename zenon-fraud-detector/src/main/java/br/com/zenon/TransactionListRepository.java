package br.com.zenon;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class TransactionListRepository implements TransactionRepository {

    private final List<Transaction> transactions;

    public TransactionListRepository(List<Transaction> transactions){
        Objects.requireNonNull(transactions);
        this.transactions = transactions;
    }

    @Override
    public Optional<Transaction> findByClientName(String name){

        try {
            return transactions.stream()
                    .filter(transaction -> transaction.origin().name().equals(name))
                    .findFirst();
        }catch (Exception ex){
            throw new IllegalArgumentException("Transacao nao encontrada para o cliente " + name);
        }

    }

    @Override
    public void save(Transaction transaction) {
        this.transactions.add(transaction);
    }
}
