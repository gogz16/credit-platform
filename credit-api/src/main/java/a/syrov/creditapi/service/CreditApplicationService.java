package a.syrov.creditapi.service;

import a.syrov.creditapi.domain.ApplicationStatus;
import a.syrov.creditapi.domain.CreditApplication;
import a.syrov.creditapi.messaging.KafkaProducerService;
import a.syrov.creditapi.messaging.events.CreditApplicationCreatedEvent;
import a.syrov.creditapi.repo.CreditApplicationRepository;
import a.syrov.creditapi.web.dto.CreditApplicationRequest;
import org.springframework.stereotype.Service;

@Service
public class CreditApplicationService {

    private final CreditApplicationRepository repo;
    private final KafkaProducerService producer;

    public CreditApplicationService(CreditApplicationRepository repo, KafkaProducerService producer) {
        this.repo = repo;
        this.producer = producer;
    }

    public Long createApplication(CreditApplicationRequest request) {
        CreditApplication app = CreditApplication.builder()
                .amount(request.getAmount())
                .termMonths(request.getTermMonths())
                .income(request.getIncome())
                .currentDebt(request.getCurrentDebt())
                .creditScore(request.getCreditScore())
                .status(ApplicationStatus.IN_PROGRESS)
                .build();

        CreditApplication saved = repo.save(app);


        var event = CreditApplicationCreatedEvent.builder()
                .applicationId(saved.getId())
                .amount(saved.getAmount())
                .termMonths(saved.getTermMonths())
                .income(saved.getIncome())
                .currentDebt(saved.getCurrentDebt())
                .creditScore(saved.getCreditScore())
                .build();

        producer.sendApplication(event);
        System.out.println("Отправил в Kafka: " + event);

        return saved.getId();
    }

    // получение статуса по id
    public String getStatus(Long id) {
        return repo.findById(id)
                .map(a -> a.getStatus().name())
                .orElse("NOT_FOUND");
    }
}
