package a.syrov.creditprocessor.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class DecisionService {

    private final BigDecimal annualRate;

    public DecisionService(@Value("${app.decision.annualRate:0.12}") double rate) {
        this.annualRate = BigDecimal.valueOf(rate);
    }


    public BigDecimal calcMonthlyPayment(BigDecimal amount, int termMonths) {
        BigDecimal monthlyRate = annualRate.divide(BigDecimal.valueOf(12), 10, RoundingMode.HALF_UP);
        if (monthlyRate.compareTo(BigDecimal.ZERO) == 0) {
            return amount.divide(BigDecimal.valueOf(termMonths), 2, RoundingMode.HALF_UP);
        }
        BigDecimal onePlusR_powN = (BigDecimal.ONE.add(monthlyRate)).pow(termMonths);
        BigDecimal numerator = amount.multiply(monthlyRate).multiply(onePlusR_powN);
        BigDecimal denominator = onePlusR_powN.subtract(BigDecimal.ONE);
        return numerator.divide(denominator, 2, RoundingMode.HALF_UP);
    }


    public boolean approve(BigDecimal income, BigDecimal currentDebtMonthly, BigDecimal newLoanMonthly) {
        BigDecimal total = currentDebtMonthly.add(newLoanMonthly);
        BigDecimal limit = income.multiply(BigDecimal.valueOf(0.5));
        return total.compareTo(limit) <= 0;
    }
}
