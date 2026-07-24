package lydevtech.cashbackcalculator;

import java.math.BigDecimal;

public class CashbackRewardEngine {
    private static final BigDecimal STANDARD_RATE = new BigDecimal("0.01");
    private static final BigDecimal BIRTHDAY_RATE = new BigDecimal("0.02");
    public BigDecimal calculate(Transaction transaction, Customer customer) {
        BigDecimal rate = STANDARD_RATE;
        if (transaction.transactionDate().getMonth() == customer.birthDate().getMonth()) {
            rate = BIRTHDAY_RATE;
        }

        return transaction.amount().multiply(rate);
    }
}
