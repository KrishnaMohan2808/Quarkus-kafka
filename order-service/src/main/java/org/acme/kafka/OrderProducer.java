package org.acme.kafka;

import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class OrderProducer {

    @Channel("orders-out")
    Emitter<String> emitter;

    public void send(String order) {
        emitter.send(order);
    }
}
