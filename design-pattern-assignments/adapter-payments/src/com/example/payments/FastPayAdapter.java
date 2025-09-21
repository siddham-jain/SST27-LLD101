package com.example.payments;

import com.example.payments.PaymentGateway;

public class FastPayAdapter implements PaymentGateway{

    private final FastPayClient client;

    public FastPayAdapter(FastPayClient client) {
        this.client = client;
    }

    @Override
    public String charge(String customerId, int amountCents) {
        return client.payNow(customerId, amountCents);
    }
}
