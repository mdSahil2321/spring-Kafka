package org.example;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
@Service

public class OrderConsumer {

    @KafkaListener(topics="order.created", groupId = "my-group")
    public void receiveMessage(String message){
        System.out.println("Received Message:" + message);
    }
}
