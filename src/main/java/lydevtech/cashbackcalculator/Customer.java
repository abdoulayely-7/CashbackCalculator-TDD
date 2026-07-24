package lydevtech.cashbackcalculator;

import java.time.LocalDate;

public record Customer(
        String id,
        LocalDate birthDate
) {
}
