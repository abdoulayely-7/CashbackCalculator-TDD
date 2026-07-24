package lydevtech.cashbackcalculator;

import java.math.BigDecimal;

public class CashbackRewardEngine {
    public BigDecimal calculate(Transaction transaction) {
        return transaction.amount()
                .multiply(new BigDecimal("0.01"));
    }
}
