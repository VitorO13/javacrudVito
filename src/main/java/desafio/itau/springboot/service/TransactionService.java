package desafio.itau.springboot.service;

import desafio.itau.springboot.model.Transaction;
import org.springframework.stereotype.Service;


import java.time.OffsetDateTime;
import java.util.DoubleSummaryStatistics;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;



@Service
public class TransactionService {
    private static final Queue<Transaction> transactions = new ConcurrentLinkedQueue<>();
    //biblioteca de lista ja que não pode usar o database

    public void  addTransaction(Transaction transaction){
        transactions.add(transaction);

    }
    public void clearTransactions(){
        transactions.clear();
    }
 //metodo que retorna as estatiscas de transações nos ultimos 60 segundos
    public static DoubleSummaryStatistics getStatistics(){
        OffsetDateTime now = OffsetDateTime.now();
        return transactions.stream()
                .filter(t -> t.getDataHora().isAfter(now.minusSeconds(60))).
                mapToDouble(Transaction:: getValor).summaryStatistics();
    }
}
//OffsetDateTime isso e uma classe ultilitaria vc n da new nela vc pega o metodo static q ta dentro dela
// lambda em Java é uma função anônima e concisa que pode ser passada como argumento para outros métodos
// representando a implementação de uma interface funcional