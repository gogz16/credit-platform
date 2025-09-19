package a.syrov.creditprocessor.messaging;

import a.syrov.creditprocessor.messaging.events.CreditApplicationCreatedEvent;
import a.syrov.creditprocessor.messaging.events.CreditDecisionEvent;
import a.syrov.creditprocessor.service.DecisionService;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class ApplicationConsumer {
    private final DecisionService decisionService;
    private final RabbitTemplate rabbitTemplate;

    public ApplicationConsumer(DecisionService decisionService, RabbitTemplate rabbitTemplate) {
        this.decisionService = decisionService;
        this.rabbitTemplate = rabbitTemplate;
    }

    @KafkaListener(topics = "credit.applications", containerFactory = "kafkaListenerContainerFactory")
    public void onApplication(CreditApplicationCreatedEvent e) {
        // текущая долговая нагрузка считаем как ежемесячный платёж по текущим долгам
        BigDecimal currentMonthly = e.getCurrentDebt();
        BigDecimal newMonthly = decisionService.calcMonthlyPayment(e.getAmount(), e.getTermMonths());
        boolean approved = decisionService.approve(e.getIncome(), currentMonthly, newMonthly);

        var decision = new CreditDecisionEvent(e.getApplicationId(), approved);

        rabbitTemplate.convertAndSend("", "credit.decisions", decision);

        System.out.println("Отправил в RabbitMQ: " + decision);
    }


}
