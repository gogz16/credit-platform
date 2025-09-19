package a.syrov.creditapi.messaging;

import a.syrov.creditapi.domain.ApplicationStatus;
import a.syrov.creditapi.repo.CreditApplicationRepository;
import a.syrov.creditapi.messaging.events.CreditDecisionEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class RabbitDecisionListener {
    private final CreditApplicationRepository repo;

    public RabbitDecisionListener(CreditApplicationRepository repo) {
        this.repo = repo;
    }

    @RabbitListener(queues = "credit.decisions")
    public void onDecision(CreditDecisionEvent event) {
        System.out.println("Получено из RabbitMQ: " + event);

        repo.findById(event.getApplicationId()).ifPresent(app -> {
            app.setStatus(event.isApproved() ? ApplicationStatus.APPROVED : ApplicationStatus.DECLINED);
            repo.save(app);
            System.out.println("Статус обновлён: " + app.getStatus());
        });
    }

}
