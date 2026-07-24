package lydevtech.cashbackcalculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

class CashbackRewardEngineTest {

    private CashbackRewardEngine engine;
    private MonthlyLimitPort monthlyLimitPort;

    private Customer customer;
    private Customer birthdayCustomer;

    @BeforeEach
    void setUp() {
        monthlyLimitPort = mock(MonthlyLimitPort.class);

        when(monthlyLimitPort.cashbackAlreadyEarned("123"))
                .thenReturn(BigDecimal.ZERO);

        engine = new CashbackRewardEngine(monthlyLimitPort);

        customer = new Customer(
                "123",
                LocalDate.of(1998, 1, 15)
        );

        birthdayCustomer = new Customer(
                "123",
                LocalDate.of(1998, 7, 15)
        );
    }

    @Test
    void doit_calculer_un_cashback_standard_de_1_pourcent() {

        Transaction transaction = new Transaction(
                new BigDecimal("100000"),
                false,
                TransactionCategory.LOISIRS,
                LocalDate.of(2026, 6, 1)
        );

        BigDecimal cashback = engine.calculate(transaction, customer);

        assertThat(cashback).isEqualByComparingTo("1000");
    }

    @Test
    void doit_appliquer_un_cashback_de_2_pourcent_pendant_le_mois_anniversaire() {

        Transaction transaction = new Transaction(
                new BigDecimal("100000"),
                false,
                TransactionCategory.LOISIRS,
                LocalDate.of(2026, 7, 20)
        );

        BigDecimal cashback = engine.calculate(transaction, birthdayCustomer);

        assertThat(cashback).isEqualByComparingTo("2000");
    }

    @Test
    void doit_deduire_500_fcfa_pour_une_transaction_a_letranger() {

        Transaction transaction = new Transaction(
                new BigDecimal("100000"),
                true,
                TransactionCategory.LOISIRS,
                LocalDate.of(2026, 7, 20)
        );

        BigDecimal cashback = engine.calculate(transaction, customer);

        assertThat(cashback).isEqualByComparingTo("500");
    }

    @Test
    void doit_retourner_zero_si_le_cashback_devient_negatif() {

        Transaction transaction = new Transaction(
                new BigDecimal("20000"),
                true,
                TransactionCategory.LOISIRS,
                LocalDate.of(2026, 7, 20)
        );

        BigDecimal cashback = engine.calculate(transaction, customer);

        assertThat(cashback).isEqualByComparingTo(BigDecimal.ZERO);
    }

    @Test
    void doit_plafonner_le_cashback_a_1000_fcfa_pour_un_achat_en_supermarche() {

        Transaction transaction = new Transaction(
                new BigDecimal("200000"),
                false,
                TransactionCategory.SUPERMARCHE,
                LocalDate.of(2026, 7, 20)
        );

        BigDecimal cashback = engine.calculate(transaction, birthdayCustomer);

        assertThat(cashback).isEqualByComparingTo("1000");
    }

    @Test
    void doit_limiter_le_cashback_au_plafond_mensuel() {

        when(monthlyLimitPort.cashbackAlreadyEarned("123"))
                .thenReturn(new BigDecimal("9800"));

        Transaction transaction = new Transaction(
                new BigDecimal("100000"),
                false,
                TransactionCategory.RESTAURANT,
                LocalDate.of(2026, 7, 20)
        );

        BigDecimal cashback = engine.calculate(transaction, customer);

        assertThat(cashback).isEqualByComparingTo("200");
    }

    @Test
    void doit_consulter_le_service_de_plafond_mensuel() {

        Transaction transaction = new Transaction(
                new BigDecimal("100000"),
                false,
                TransactionCategory.RESTAURANT,
                LocalDate.of(2026, 7, 20)
        );

        engine.calculate(transaction, customer);

        verify(monthlyLimitPort, times(1))
                .cashbackAlreadyEarned("123");
    }
}