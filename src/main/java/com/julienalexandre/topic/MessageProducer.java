package com.julienalexandre.topic;

import com.julienalexandre.activemq.Message;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

@Component
public class MessageProducer {

    private final JmsTemplate jmsTemplate;

    public MessageProducer(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
    }

    public void sendMessage(Message message) {
        jmsTemplate.convertAndSend("Topic.Sandbox", message);
    }

}
