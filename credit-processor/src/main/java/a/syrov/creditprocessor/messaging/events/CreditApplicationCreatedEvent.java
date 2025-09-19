package a.syrov.creditprocessor.messaging.events;

import java.math.BigDecimal;

public class CreditApplicationCreatedEvent {
    private Long applicationId;
    private BigDecimal amount;
    private Integer termMonths;
    private BigDecimal income;
    private BigDecimal currentDebt;
    private Integer creditScore;

    public CreditApplicationCreatedEvent() {}

    public CreditApplicationCreatedEvent(Long applicationId,
                                         BigDecimal amount,
                                         Integer termMonths,
                                         BigDecimal income,
                                         BigDecimal currentDebt,
                                         Integer creditScore) {
        this.applicationId = applicationId;
        this.amount = amount;
        this.termMonths = termMonths;
        this.income = income;
        this.currentDebt = currentDebt;
        this.creditScore = creditScore;
    }

    public Long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public Integer getTermMonths() {
        return termMonths;
    }

    public void setTermMonths(Integer termMonths) {
        this.termMonths = termMonths;
    }

    public BigDecimal getIncome() {
        return income;
    }

    public void setIncome(BigDecimal income) {
        this.income = income;
    }

    public BigDecimal getCurrentDebt() {
        return currentDebt;
    }

    public void setCurrentDebt(BigDecimal currentDebt) {
        this.currentDebt = currentDebt;
    }

    public Integer getCreditScore() {
        return creditScore;
    }

    public void setCreditScore(Integer creditScore) {
        this.creditScore = creditScore;
    }
}

