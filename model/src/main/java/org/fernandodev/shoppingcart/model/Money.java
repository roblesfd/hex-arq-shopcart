package org.fernandodev.shoppingcart.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;
import java.util.Objects;

public record Money(BigDecimal amount, Currency currency) {
    private static final int SCALE = 2;
    private static final RoundingMode ROUNDING = RoundingMode.HALF_UP;

    // Constructor canonico compacto -> Aqui vienen las invariantes
    public Money {
        Objects.requireNonNull(amount, "El monto no puede ser null");
        Objects.requireNonNull(currency, "La moneda no puede ser null");

        if(amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Money no puede tener un valor negativo en amount");
        }
        amount = amount.setScale(SCALE, ROUNDING);
    }

    // Factory methods
    public static Money of(BigDecimal amount, Currency currency) {
        return new Money(amount, currency);
    }

    public static Money zero(Currency currency) {
        return new Money(BigDecimal.ZERO, currency);
    }

    // Operaciones de dominio
    public Money add(Money other) {
        validateCurrency(other);
        return new Money(this.amount.add(other.amount), currency);
    }

    public Money subtract(Money other) {
        validateCurrency(other);
        BigDecimal result = this.amount.subtract(other.amount);

        if(result.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Money resultante no puede ser negativo");
        }

        return new Money(result, currency);
    }

    public Money multiply(int factor) {
        if(factor < 0){
            throw new IllegalArgumentException("Multiplicador no puede ser negativo");
        }
        return new Money(this.amount.multiply(BigDecimal.valueOf(factor)), currency);
    }

    public boolean isZero() {
        return amount.compareTo(BigDecimal.ZERO) == 0;
    }

    public boolean greaterThan(Money other) {
        return amount.compareTo(other.amount) > 0;
    }

    public boolean lessThan(Money other) {
        return amount.compareTo(other.amount) < 0;
    }

    public void validateCurrency(Money other) {
        Objects.requireNonNull(other, "Money no puede ser null");

        if(!this.currency.equals(other.currency)) {
            throw new IllegalArgumentException("Las monedas no coinciden");
        }
    }
}
