package lydevtech.cashbackcalculator;

import java.math.BigDecimal;

public class CashbackRewardEngine {

    private final MonthlyLimitPort monthlyLimitPort;

    public CashbackRewardEngine(MonthlyLimitPort monthlyLimitPort) {
        this.monthlyLimitPort = monthlyLimitPort;
    }

    private static final BigDecimal STANDARD_RATE = new BigDecimal("0.01");
    private static final BigDecimal BIRTHDAY_RATE = new BigDecimal("0.02");
    private static final BigDecimal FOREIGN_FEE = new BigDecimal("500");
    private static final BigDecimal SUPERMARKET_CAP = new BigDecimal("1000");
    private static final BigDecimal MONTHLY_CAP = new BigDecimal("10000");

    public BigDecimal calculate(Transaction transaction, Customer customer) {

        BigDecimal cashback = transaction.amount()
                .multiply(determineRate(transaction, customer));

        cashback = applyForeignFee(cashback, transaction);
        cashback = applyCategoryCap(cashback, transaction);
        cashback = applyMonthlyCap(cashback, customer);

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

    private BigDecimal applyMonthlyCap(BigDecimal cashback, Customer customer) {

        BigDecimal alreadyEarned =
                monthlyLimitPort.cashbackAlreadyEarned(customer.id());

        BigDecimal remaining =
                MONTHLY_CAP.subtract(alreadyEarned);

        if (remaining.compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO;
        }

        return cashback.min(remaining);
    }
}
