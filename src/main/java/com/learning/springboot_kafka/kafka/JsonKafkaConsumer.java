package com.learning.springboot_kafka.kafka;

import com.learning.springboot_kafka.payload.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class JsonKafkaConsumer {

    private static final Logger logger = LoggerFactory.getLogger(JsonKafkaConsumer.class);

    @KafkaListener(topics = "kafkaJsonTopic", groupId = "myGroup")
    public void consume(User message) {
        logger.info("Received Json Message: {}", message.toString());
    }
}
