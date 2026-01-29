package org.acme.kafka;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/orders")
@Consumes(MediaType.TEXT_PLAIN)
@Produces(MediaType.TEXT_PLAIN)
public class OrderResource {

    @Inject
    OrderProducer producer;

    @POST
    public String createOrder(String order) {
        producer.send(order);
        return "Order sent to Kafka: " + order;
    }
}
