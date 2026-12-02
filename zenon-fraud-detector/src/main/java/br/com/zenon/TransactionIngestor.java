package br.com.zenon;


import java.io.FileInputStream;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class TransactionIngestor {

    public List<Transaction> read(String filename){
        Path path = Path.of(filename);

        try{

            List<String> lines = Files.readAllLines(path);

            return lines
                    .stream()
                    .skip(1)
                    .limit(1000)
                    .map(this::parseTransaction)
                    .filter(Optional::isPresent)
                    .map(Optional::get)
                    .toList();

        }catch (Exception ex){
            throw new RuntimeException("ERROR RUNTIME EXCEPTION", ex);
        }
    }
    /**
    public List<Transaction> dataIngestor(String archiveName){
        List<Transaction> transactions = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(archiveName)){
            Scanner scanner = new Scanner(fis);

            int lineCount = 0;
            while (scanner.hasNextLine()){
                String line = scanner.nextLine();
                lineCount++;

                if (lineCount == 1){
                    continue;
                    //primeira linha
                }
                if (lineCount > 1001){
                    break;
                }

                var transaction = parseTransaction(line);

                transactions.add(transaction);
            }

        }catch (Exception ex){
            new RuntimeException("ERROR RUNTIME EXCEPTION", ex);
        }

        return transactions;
    }
    */
    private Optional<Transaction> parseTransaction(String line) {
        try {

            String[] chunks = line.split(",");

            int step = Integer.parseInt(chunks[0]);

            TransactionType type = TransactionType.valueOf(chunks[1]);
            // NAO EXISTE UM VERIFICA SE TEM TYPE ENUM ?


            if(chunks[2] == null || chunks[2].trim().isEmpty() || chunks[2].isBlank()) throw new IllegalArgumentException("O valor está fora de range.");

            BigDecimal amount = new BigDecimal(chunks[2]);
            boolean isFraud = "1".equals(chunks[9]);
            boolean isFlaggedFraud = "1".equals(chunks[10]);
            TransactionCustomer origin = new TransactionCustomer(chunks[3], new BigDecimal(chunks[4]), new BigDecimal(chunks[5]));
            TransactionCustomer recipient = new TransactionCustomer(chunks[6], new BigDecimal(chunks[7]), new BigDecimal(chunks[8]));

            return Optional.of(new Transaction(step, type, amount, origin, recipient, isFraud, isFlaggedFraud));

        } catch (Exception e) {
            System.err.println("Erro ao fazer parse: " + line + " | " + e);
            //e.printStackTrace();
            return Optional.empty();
        }
    }

}
