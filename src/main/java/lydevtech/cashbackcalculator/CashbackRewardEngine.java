package lydevtech.cashbackcalculator;

import java.math.BigDecimal;

public class CashbackRewardEngine {

    private static final BigDecimal STANDARD_RATE = new BigDecimal("0.01");
    private static final BigDecimal BIRTHDAY_RATE = new BigDecimal("0.02");
    private static final BigDecimal FOREIGN_FEE = new BigDecimal("500");
    private static final BigDecimal SUPERMARKET_CAP = new BigDecimal("1000");

    public BigDecimal calculate(Transaction transaction, Customer customer) {

        BigDecimal cashback = transaction.amount()
                .multiply(determineRate(transaction, customer));

        cashback = applyForeignFee(cashback, transaction);
        cashback = applyCategoryCap(cashback, transaction);

        return cashback;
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

    private BigDecimal applyCategoryCap(BigDecimal cashback, Transaction transaction) {

        if (transaction.category() == TransactionCategory.SUPERMARCHE) {
            return cashback.min(SUPERMARKET_CAP);
        }

        return cashback;
    }
}
