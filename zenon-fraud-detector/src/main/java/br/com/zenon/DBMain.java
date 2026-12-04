package br.com.zenon;

import java.util.List;

public class DBMain {
    static void main() {
        ConnectionFactory.getConnection();
        IO.println("CONEXAO COM O DB CRIADA!");

        var repository = new TransactionaSQLRepository();

        var transactionInjestor = new TransactionIngestor();

        var pathCsv = "data/sourceArchive-data.csv";

        List<Transaction> transactions = transactionInjestor.read(pathCsv);

        IO.println(transactions.size());

        long startTimeSql = System.nanoTime();
        IO.println("INICIO DO SAVE DAS TRANSACOES");
        transactions.forEach(repository::save);
        IO.println("FIM DO SAVE DAS TRANSACOES");
        long endTimeSql = System.nanoTime();


        IO.println("Tempo de save 10.000 linhas: (ms) " + ((endTimeSql - startTimeSql) / 1_000_000.0));

        //repository.findByClientName("C840083671");

    }
}
