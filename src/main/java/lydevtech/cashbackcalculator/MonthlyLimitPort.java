package lydevtech.cashbackcalculator;

import java.math.BigDecimal;

public interface MonthlyLimitPort {
    BigDecimal cashbackAlreadyEarned(String customerId);
}
