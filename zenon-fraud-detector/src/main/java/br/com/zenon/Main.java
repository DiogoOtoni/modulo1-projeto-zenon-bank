package br.com.zenon;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        //branch2();
        //branch3();
        //branch4();
        //branch5();
        //branch6();
        branch7();
    }

    static void branch7(){
        var pathCsv = "data/sourceArchive-data.csv";
        var transactionReport = new TransactionReport();
        TransactionReport.Statistics statistics = transactionReport.generateReport(pathCsv);

        IO.println("""
                Total de linhas: %d
                "Total de fraudes: %d
                "Valor total transacionado: %.2f
                """.formatted(statistics.totalTransactions(), statistics.totalFrauds(), statistics.totalAmount()));


    }

    static void branch6(){
        var pathCsv = "data/sourceArchive-data.csv";
        var transactionInjestor = new TransactionIngestor();
        List<Transaction> transactions = transactionInjestor.read(pathCsv);

        TransactionRepository transactionRepository;

        transactionRepository = new TransactionListRepository(transactions);
        IO.println(transactionRepository.findByClientName("C1231006815"));
        IO.println(transactionRepository.findByClientName("C12345"));

        long startTimeList = System.nanoTime();
        transactionRepository.findByClientName("C1868032458")
                .ifPresentOrElse(IO::println, () -> IO.println("NAO ENCONTRADO E NAO MEDIDO"));
        long endTimeList = System.nanoTime();

        IO.println("Tempo de busca: (ms) " + ((endTimeList - startTimeList) / 1_000_000.0));


        transactionRepository = new TransactionMapRepository(transactions);

        long startTimeMap = System.nanoTime();
        transactionRepository.findByClientName("C1868032458")
                .ifPresentOrElse(IO::println, () -> IO.println("NAO ENCONTRADO E NAO MEDIDO"));
        long endTimeMap = System.nanoTime();

        IO.println("Tempo de busca: (ms) " + ((endTimeMap - startTimeMap) / 1_000_000.0));
    }

    static void branch5(){
        var pathCsv = "data/sourceArchive-data.csv";
        var transactionInjestor = new TransactionIngestor();
        List<Transaction> transactions = transactionInjestor.read(pathCsv);
        var fraudAnalyzer = new FraudAnalyzer(transactions);

        IO.println("1 - Total de Fraudes: " + fraudAnalyzer.countFrauds());

        IO.println("2 - Fraudes de maior valor: " );
        List<BigDecimal> topValueAmount = fraudAnalyzer.topValueAmountFrauds(3);
        topValueAmount.forEach(amount -> IO.println("%.2f".formatted(amount)));

        IO.println("3 - Clientes Suspeitos: ");
        List<String> suspectClients = fraudAnalyzer.suspectNamesFrauds(5);
        suspectClients.forEach(IO::println);

        IO.println("4 - Prejuízo Total: " + fraudAnalyzer.totalValueFrauds());

        IO.println("5 - Fraudes por Tipo: ");
        Map<TransactionType, Long> fraudCountByType = fraudAnalyzer.fraudsByType();
        fraudCountByType.forEach((type, count) -> IO.println("- %s: %d".formatted(type, count)));

    }

    static void branch4(){
        var pathCsv = "data/paysim_with_bad_data.csv";
        var transactionInjestor = new TransactionIngestor();

        List<Transaction> transactions = transactionInjestor.read(pathCsv);

        IO.println(transactions.size());

        transactions.forEach(IO::println);
    }

    static void branch3(){
        var pathCsv = "data/sourceArchive-data.csv";
        var transactionInjestor = new TransactionIngestor();
        List<Transaction> transactions = transactionInjestor.read(pathCsv);
        transactions.stream().limit(10).forEach(IO::println);
    }

    static void branch2() {
        var origin1 = new TransactionCustomer("C1231006815", new BigDecimal("170136.6"), new BigDecimal("160296.36"));
        var recipient1 = new TransactionCustomer("M1979787155", new BigDecimal("0.0"), new BigDecimal("0.0"));
        var transaction1 = new Transaction(1, TransactionType.PAYMENT, new BigDecimal("9839.64"), origin1, recipient1, false, false);

        var origin2 = new TransactionCustomer("C1280323807", new BigDecimal("850002.52"), new BigDecimal("0.0"));
        var recipient2 = new TransactionCustomer("C873221189", new BigDecimal("6510099.11"), new BigDecimal("7360101.63"));
        var transaction2 = new Transaction(2, TransactionType.CASH_OUT, new BigDecimal("850002.52"), origin2, recipient2, true, false);

        //IO.println(transaction1);
        //IO.println(transaction2);
    }
}
