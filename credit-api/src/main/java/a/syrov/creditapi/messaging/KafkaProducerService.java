package a.syrov.creditapi.messaging;

import a.syrov.creditapi.messaging.events.CreditApplicationCreatedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {
    private final KafkaTemplate<String, CreditApplicationCreatedEvent> kafkaTemplate;

    public KafkaProducerService(KafkaTemplate<String, CreditApplicationCreatedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendApplication(CreditApplicationCreatedEvent event) {
        kafkaTemplate.send("credit.applications", event);
    }
}
