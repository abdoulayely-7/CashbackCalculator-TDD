package lydevtech.cashbackcalculator;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Transaction(
        BigDecimal amount,
//        boolean foreign,
        TransactionCategory category,
         LocalDate transactionDate
) {
}
