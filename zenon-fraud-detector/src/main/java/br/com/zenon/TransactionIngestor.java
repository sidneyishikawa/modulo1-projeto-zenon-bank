package br.com.zenon;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class TransactionIngestor {

       public List<Transaction> read (String filename) {
            Path path = Path.of(filename);
            try {
                List<String> lines = Files.readAllLines(path);
               return lines.stream()
                .skip(1)
                .limit(1001)
                .map(this::parseTransation)
                .toList();
            } catch (Exception ex) {
                throw new RuntimeException("erro ao ler o arquivo  " + filename, ex);

            }
        }

    private  Transaction parseTransation(String line) {
        String[] chunks = line.split(",");
        int step = Integer.parseInt(chunks[0]);
        TransactionType type = TransactionType.valueOf(chunks[1]);
        BigDecimal amount = new BigDecimal(chunks[2]);
        var origin = new TransactionCustomer(chunks[3], new BigDecimal(chunks[4]) , new BigDecimal(chunks[5]) );
        var recipient = new TransactionCustomer(chunks[6], new BigDecimal(chunks[7]) , new BigDecimal(chunks[8]) );
        var isFraudStr = chunks[9];
        boolean isFraud ="1".equals(isFraudStr);
        var isFlaggedFraudStr = chunks[10];
        boolean isFlagged = "1".equals(isFlaggedFraudStr);
        return  new Transaction(step,type,amount,origin,recipient,isFraud,isFlagged);
    }
}
