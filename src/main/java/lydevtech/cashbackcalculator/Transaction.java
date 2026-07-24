package lydevtech.cashbackcalculator;

import java.math.BigDecimal;

public record Transaction(
        BigDecimal amount,
//        boolean foreign,
        TransactionCategory category
) {
}
