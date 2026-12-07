package io.crisp.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public record Money(BigDecimal amount, Currency currency) {
    public Money {
        Objects.requireNonNull(amount, "Amount cannot be null!");
        Objects.requireNonNull(currency, "Currency cannot be null!");

        amount = amount.setScale(2, RoundingMode.HALF_UP);

        if (amount.signum() < 0) {
            throw new IllegalArgumentException("Amount cannot be negative!");
        }
    }

    public Money plus(Money money) {
        if (!this.currency.equals(money.currency)) {
            throw new IllegalArgumentException("Money must have same currency!");
        }

        return new Money(this.amount.add(money.amount), currency);
    }

    public Money times(int times) {
        return new Money(this.amount.multiply(BigDecimal.valueOf(times)), currency);

    }

    public static Money of(String amount) {
        return new Money(new BigDecimal(amount),  Currency.USD);
    }

    public static Money zero() {
        return new Money(BigDecimal.ZERO,  Currency.USD);
    }

    public boolean isPositive() {
        return this.amount.signum() > 0;
    }

    public String format() {
        return this.amount + " " + this.currency;
    }
}