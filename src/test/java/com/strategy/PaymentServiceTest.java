package com.strategy;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class PaymentServiceTest {
    @Autowired
    PaymentService cashPaymentImpl;
    @Autowired
    private CardPaymentImpl cardPaymentImpl;

    @Test
    void payWithCardAndCashTest() {

        assertEquals("Paid 500 using Cash",cashPaymentImpl.pay(500));
        assertEquals("Paid 500 using Card",cardPaymentImpl.pay(500));

    }

    @Test
    void payWithCashTest() {
        assertEquals("Paid 500 using Cash",cashPaymentImpl.pay(500));
    }

}