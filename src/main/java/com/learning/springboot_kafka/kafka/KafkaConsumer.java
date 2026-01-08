package com.learning.springboot_kafka.kafka;

import com.learning.springboot_kafka.payload.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {

    private static final Logger logger = LoggerFactory.getLogger(KafkaConsumer.class);

    @KafkaListener(topics = "kafkaTopic", groupId = "myGroup")
    public void consume(String message) {
        logger.info("Received Message: {}", message);
    }
}
