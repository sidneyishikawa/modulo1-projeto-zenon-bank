package br.com.zenon;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class FrauldAnalyzer {

    public final List<Transaction> trasactions;

 public FrauldAnalyzer(List<Transaction> transactions){
     Objects.requireNonNull(transactions);
     this.trasactions = transactions;
        }


    public long fraudCounter() {

     return trasactions
             .stream()
             .filter(transaction -> transaction.isFraud())
             .count();

    }

    public List<Transaction> findHighestValueFrauds(int quant) {
     return  trasactions
             .stream()
             .filter(Transaction::isFraud)
             .sorted(Comparator.comparing(Transaction:: amount).reversed())
             .limit(quant)
             .toList();


    }

    public List<String> findTopClients(int limit) {

        return  trasactions
                .stream()
                .filter(Transaction::isFraud)
                .sorted(Comparator.comparing(Transaction:: amount).reversed())
                .map( transaction -> transaction.origin().name() )
                .distinct()
                .limit(limit)
                .toList();

    }

    public BigDecimal calculatetotalFraudLoss() {
        return  trasactions
                .stream()
                .filter(Transaction::isFraud)
                .map(Transaction::amount)
                .reduce(BigDecimal.ZERO,BigDecimal::add);


    }

    public Map<TransactionType, Long> countFraudsByType() {

        return  trasactions
                .stream()
                .filter(Transaction::isFraud)
                .collect(Collectors.groupingBy(Transaction::type,Collectors.counting()));

    }
}
