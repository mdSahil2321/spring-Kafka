package org.example;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
@Service

public class OrderProducer {
    private final KafkaTemplate<String, String> kafkaTemplate;
    public OrderProducer(KafkaTemplate<String, String >kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(String orderId){
        kafkaTemplate.send("order.created",orderId);
        System.out.println("Message Sent:" + orderId);
    }


}
