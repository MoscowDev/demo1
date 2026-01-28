package com.strategy;

import org.springframework.stereotype.Service;

@Service("cashPaymentImpl")
public class CashPaymentImpl implements  PaymentService {

    @Override
    public String pay(int amount) {
        return "Paid " + amount + " using Cash";
    }
}
