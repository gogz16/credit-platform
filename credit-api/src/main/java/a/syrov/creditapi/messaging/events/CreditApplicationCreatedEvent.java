package a.syrov.creditapi.messaging.events;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreditApplicationCreatedEvent {
    private Long applicationId;
    private BigDecimal amount;
    private Integer termMonths;
    private BigDecimal income;
    private BigDecimal currentDebt;
    private Integer creditScore;
}
