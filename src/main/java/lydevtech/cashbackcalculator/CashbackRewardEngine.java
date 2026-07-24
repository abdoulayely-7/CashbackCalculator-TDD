package lydevtech.cashbackcalculator;

import java.math.BigDecimal;

public class CashbackRewardEngine {
    private static final BigDecimal STANDARD_RATE = new BigDecimal("0.01");
    private static final BigDecimal BIRTHDAY_RATE = new BigDecimal("0.02");
    public BigDecimal calculate(Transaction transaction, Customer customer) {
        return transaction.amount().multiply(determineRate(transaction, customer));
    }

    private BigDecimal determineRate(Transaction transaction, Customer customer) {
        if (transaction.transactionDate().getMonth() == customer.birthDate().getMonth()) {
            return BIRTHDAY_RATE;
        }
        return STANDARD_RATE;
    }
}
