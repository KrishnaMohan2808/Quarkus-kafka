package org.acme.kafka;

import org.eclipse.microprofile.reactive.messaging.Incoming;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class OrderConsumer {

    @Incoming("orders-in")
    public void consume(String order) {
        System.out.println("Consumed order: " + order);
    }
}
