package lydevtech.cashbackcalculator;

import java.math.BigDecimal;

public class CashbackRewardEngine {
    private static final BigDecimal STANDARD_RATE = new BigDecimal("0.01");
    public BigDecimal calculate(Transaction transaction) {
        return transaction.amount()
                .multiply(STANDARD_RATE);
    }
}
