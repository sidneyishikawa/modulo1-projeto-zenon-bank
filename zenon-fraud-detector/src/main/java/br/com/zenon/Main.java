package br.com.zenon;



import java.awt.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args){
      var t1 =  new Transaction(1,TransactionType.PAYMENT,new BigDecimal("9838.64"),
               new TransactionCustomer("C1231006815", new BigDecimal("170136.0"), new BigDecimal("160296.36")),
               new TransactionCustomer("M1979787155", new BigDecimal("0.0"), new BigDecimal("0.0")),false,false

               );
    var t2 =  new Transaction(743,TransactionType.CASH_OUT,new BigDecimal("850002.52"),
            new TransactionCustomer("C1280323807", new BigDecimal("850002.52"), new BigDecimal("0.0")),
            new TransactionCustomer("C873221189", new BigDecimal("6510099.11"), new BigDecimal("7360101.63")),true,false

    );
    IO.println(t1);
    IO.println(t2);
 IO.println("---------------------------------------------------------------------");
    var transactionIngestor = new TransactionIngestor();

       List<Transaction> transactions = transactionIngestor.read("data/PS_20174392719_1491204439457_log.csv");
       transactions.stream().limit(10).forEach(IO::println);
        IO.println(transactions);

        IO.println("---------------------------------------------------------------------");


        List<Transaction> transactionsBadData = transactionIngestor.read("data/tratamentoErro.csv");
       // transactions.stream().limit(10).forEach(IO::println);
        IO.println(transactionsBadData.size());
        transactionsBadData.stream().limit(10).forEach(IO::println);
        var fraudAnalyzer = new FrauldAnalyzer(transactions);
        long fraudCounter = fraudAnalyzer.fraudCounter();
        IO.println("Total de Fraudes  " + fraudCounter);
        List<Transaction> highFrauds = fraudAnalyzer.findHighestValueFrauds(3);
        IO.println("Top 3  fraudes ");
        highFrauds.stream().map(Transaction::amount).forEach(IO::println);

        IO.println("Top 3  nomes  ");
        List<String> nomessuspeitos = fraudAnalyzer.findTopClients(5);
        nomessuspeitos.forEach(IO::println);
        IO.println("Prejuizo total  ");
        BigDecimal totalFraudLoss = fraudAnalyzer.calculatetotalFraudLoss();
        IO.println(totalFraudLoss);

        Map<TransactionType,Long> countbyType = fraudAnalyzer.countFraudsByType();
        IO.println("Frauldes por tipo  " + countbyType);

   }



}