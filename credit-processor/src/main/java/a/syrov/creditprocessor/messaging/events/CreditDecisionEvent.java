package a.syrov.creditprocessor.messaging.events;

public class CreditDecisionEvent {
    private Long applicationId;
    private boolean approved;

    public CreditDecisionEvent() {}

    public CreditDecisionEvent(Long applicationId, boolean approved) {
        this.applicationId = applicationId;
        this.approved = approved;
    }

    public Long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }

    public boolean isApproved() {
        return approved;
    }

    public void setApproved(boolean approved) {
        this.approved = approved;
    }
}
