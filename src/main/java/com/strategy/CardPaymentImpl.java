package com.strategy;

import org.springframework.stereotype.Service;

@Service("cardPaymentImpl")
public class CardPaymentImpl implements PaymentService {
    @Override
    public String  pay(int amount) {
       return "Paid " + amount + " using Card";
    }
}
