package io.crisp.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MoneyTest {

    Money quarter;

    @BeforeEach
    void setup() {
        quarter = Money.of("0.25");
    }

    @Test
    void of_differentScale_isEquivalent() {
        assertEquals(Money.of("2.50"), Money.of("2.5"));
    }

    @Test
    void of_negativeAmount_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> Money.of("-1.25"));
    }

    @Test
    void plus_tenAndTwentyCents_equalsThirtyCents() {
        Money thirtyCents = Money.of("0.30");
        Money alsoThirtyCents = Money.of("0.10").plus(Money.of("0.20"));
        assertEquals(thirtyCents, alsoThirtyCents);
    }

    @Test
    void plus_quarterAndTenCents_equalsThirtyFiveCents() {
        Money m1 = quarter.plus(Money.of("0.10"));
        Money m2 = Money.of("0.35");

        assertEquals(m2, m1);
    }

    @Test
    void plus_differentCurrencies_throwsException() {
        BigDecimal unit = new BigDecimal(1);
        Money dollar = new Money(unit, Currency.USD);
        Money euro = new Money(unit, Currency.EUR);

        assertThrows(IllegalArgumentException.class, () -> dollar.plus(euro));
    }

    @Test
    void times_sixtyCentsBySeven_equalsFourTwenty() {
        Money m1 = Money.of("0.60").times(7);
        Money m2 = Money.of("4.20");

        assertEquals(m2, m1);
    }

    @Test
    void zero_zeroTimesFive_equalsZero() {
        Money nothing =  Money.of("0");

        assertEquals(Money.zero(), nothing.times(5));
    }
}