package br.com.zenon;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FraudAnalyzer {

    private final List<Transaction> transactions;

    public FraudAnalyzer(List<Transaction> transactions){
        Objects.requireNonNull(transactions);
        this.transactions = transactions;
    }

    public long countFrauds(){
        return getFraudStream().count();
    }


    public List<BigDecimal> topValueAmountFrauds(int limit){
        return getFraudStream()
                .map(Transaction::amount)
                .sorted(Comparator.reverseOrder())
                .limit(limit)
                .toList();
    }

    public List<String> suspectNamesFrauds(int limit) {
        return getFraudStream()
                .sorted(Comparator.comparing(Transaction::amount).reversed())
                .map(transaction -> transaction.origin().name())
                .distinct()
                .limit(limit)
                .toList();
    }

    public BigDecimal totalValueFrauds() {
        return getFraudStream()
                .map(Transaction::amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Map<TransactionType, Long> fraudsByType() {
        return getFraudStream()
                .collect(Collectors.groupingBy(Transaction::type, Collectors.counting()));
    }


    private Stream<Transaction> getFraudStream() {
        return transactions.stream().filter(Transaction::isFraud);
    }
}

