package lydevtech.cashbackcalculator;

import java.math.BigDecimal;

public class CashbackRewardEngine {

    private static final BigDecimal STANDARD_RATE = new BigDecimal("0.01");
    private static final BigDecimal BIRTHDAY_RATE = new BigDecimal("0.02");
    private static final BigDecimal FOREIGN_FEE = new BigDecimal("500");

    public BigDecimal calculate(Transaction transaction, Customer customer) {

        BigDecimal cashback = transaction.amount()
                .multiply(determineRate(transaction, customer));

        return applyForeignFee(cashback, transaction);
    }

    private BigDecimal determineRate(Transaction transaction, Customer customer) {
        return transaction.transactionDate().getMonth() == customer.birthDate().getMonth()
                ? BIRTHDAY_RATE
                : STANDARD_RATE;
    }

    private BigDecimal applyForeignFee(BigDecimal cashback, Transaction transaction) {

        if (!transaction.foreign()) {
            return cashback;
        }

        return cashback.subtract(FOREIGN_FEE).max(BigDecimal.ZERO);
    }
}
