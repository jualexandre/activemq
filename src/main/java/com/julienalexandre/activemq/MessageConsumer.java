package com.julienalexandre.activemq;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

@Component
public class MessageConsumer {

    @JmsListener(destination = "Queue.Sandbox")
    public void receiveMessage(Message message) {
        System.out.println("Received message: " + message.getText());
    }

}
