package a.syrov.creditapi.web.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreditApplicationRequest {
    private BigDecimal amount;
    private Integer termMonths;
    private BigDecimal income;
    private BigDecimal currentDebt;
    private Integer creditScore;
}
