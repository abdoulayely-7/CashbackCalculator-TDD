package lydevtech.cashbackcalculator;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class CashbackRewardEngineTest {
    @Test
    void doit_calculer_un_cashback_standard_de_1_pourcent() {
        // Arrange
        CashbackRewardEngine engine = new CashbackRewardEngine();
        Transaction transaction = new Transaction(
                new BigDecimal("100000"),
                TransactionCategory.SUPERMARCHE
        );

        // Act
        BigDecimal cashback = engine.calculate(transaction);

        // Assert
        assertThat(cashback).isEqualByComparingTo("1000");
    }
}
