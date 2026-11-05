package br.com.zenon;

import br.com.zenon.Transaction;

import java.math.BigDecimal;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        var origin1 = new TransactionCustomer("C1231006815", BigDecimal.valueOf(170136.6), BigDecimal.valueOf(160296.36));
        var recipient1 = new TransactionCustomer("M1979787155", BigDecimal.valueOf(0.0), BigDecimal.valueOf(0.0));
        var transaction1 = new Transaction(1, TransactionType.PAYMENT, BigDecimal.valueOf(9839.64), origin1, recipient1, false,  false);

        var origin2 = new TransactionCustomer("C1280323807", BigDecimal.valueOf(850002.52), BigDecimal.valueOf(0.0));
        var recipient2 = new TransactionCustomer("C873221189", BigDecimal.valueOf(6510099.11), BigDecimal.valueOf(7360101.63));
        var transaction2 = new Transaction(2, TransactionType.CASH_OUT, new BigDecimal("850002.52"), origin2, recipient2,true,  false);

        IO.println(transaction1);
        IO.println(transaction2);
    }
    }
