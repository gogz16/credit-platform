package a.syrov.creditapi.messaging;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaConfig {
    @Bean
    public NewTopic creditApplicationsTopic() {
        return new NewTopic("credit.applications", 1, (short) 1);
    }
}
