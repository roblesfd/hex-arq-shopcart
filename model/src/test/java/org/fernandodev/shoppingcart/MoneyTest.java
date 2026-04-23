package org.fernandodev.shoppingcart;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.Currency;
import org.fernandodev.shoppingcart.model.Money;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MoneyTest {
  private Currency mxn;
  private Currency usd;

  @BeforeEach
  void setUp() {
    mxn = Currency.getInstance("MXN");
    usd = Currency.getInstance("USD");
  }

  @Test
  void shouldCreateMoneySuccessfully() {
    Money money = Money.of(new BigDecimal("150.50"), mxn);

    assertEquals(new BigDecimal("150.50"), money.amount());
    assertEquals(mxn, money.currency());
  }

  @Test
  void shouldRoundAmountToTwoDecimals() {
    Money money = Money.of(new BigDecimal("10.555"), mxn);

    assertEquals(new BigDecimal("10.56"), money.amount());
  }

  @Test
  void shouldThrowExceptionWhenAmountIsNull() {
    assertThrows(NullPointerException.class, () -> new Money(null, mxn));
  }

  @Test
  void shouldThrowExceptionWhenCurrencyIsNull() {
    assertThrows(NullPointerException.class, () -> new Money(new BigDecimal("10.00"), null));
  }

  @Test
  void shouldThrowExceptionWhenAmountIsNegative() {
    assertThrows(IllegalArgumentException.class, () -> Money.of(new BigDecimal("-1.00"), mxn));
  }

  @Test
  void shouldCreateZeroMoney() {
    Money money = Money.zero(mxn);

    assertTrue(money.isZero());
    assertEquals(new BigDecimal("0.00"), money.amount());
  }

  @Test
  void shouldAddMoneySuccessfully() {
    Money first = Money.of(new BigDecimal("100.00"), mxn);
    Money second = Money.of(new BigDecimal("50.00"), mxn);

    Money result = first.add(second);

    assertEquals(new BigDecimal("150.00"), result.amount());
  }

  @Test
  void shouldSubtractMoneySuccessfully() {
    Money first = Money.of(new BigDecimal("100.00"), mxn);
    Money second = Money.of(new BigDecimal("40.00"), mxn);

    Money result = first.subtract(second);

    assertEquals(new BigDecimal("60.00"), result.amount());
  }

  @Test
  void shouldThrowExceptionWhenSubtractResultsNegative() {
    Money first = Money.of(new BigDecimal("50.00"), mxn);
    Money second = Money.of(new BigDecimal("100.00"), mxn);

    IllegalArgumentException exception =
        assertThrows(IllegalArgumentException.class, () -> first.subtract(second));

    assertEquals("Money resultante no puede ser negativo", exception.getMessage());
  }

  @Test
  void shouldMultiplyMoneySuccessfully() {
    Money money = Money.of(new BigDecimal("25.00"), mxn);

    Money result = money.multiply(4);

    assertEquals(new BigDecimal("100.00"), result.amount());
  }

  @Test
  void shouldMultiplyByZeroSuccessfully() {
    Money money = Money.of(new BigDecimal("25.00"), mxn);

    Money result = money.multiply(0);

    assertTrue(result.isZero());
  }

  @Test
  void shouldThrowExceptionWhenMultiplyByNegativeFactor() {
    Money money = Money.of(new BigDecimal("25.00"), mxn);

    IllegalArgumentException exception =
        assertThrows(IllegalArgumentException.class, () -> money.multiply(-1));

    assertEquals("Multiplicador no puede ser negativo", exception.getMessage());
  }

  @Test
  void shouldReturnTrueWhenGreaterThanOther() {
    Money first = Money.of(new BigDecimal("200.00"), mxn);
    Money second = Money.of(new BigDecimal("100.00"), mxn);

    assertTrue(first.greaterThan(second));
  }

  @Test
  void shouldReturnTrueWhenLessThanOther() {
    Money first = Money.of(new BigDecimal("50.00"), mxn);
    Money second = Money.of(new BigDecimal("100.00"), mxn);

    assertTrue(first.lessThan(second));
  }

  @Test
  void shouldThrowExceptionWhenAddingDifferentCurrencies() {
    Money first = Money.of(new BigDecimal("100.00"), mxn);
    Money second = Money.of(new BigDecimal("50.00"), usd);

    assertThrows(IllegalArgumentException.class, () -> first.add(second));
  }

  @Test
  void shouldValidateCurrencySuccessfully() {
    Money first = Money.of(new BigDecimal("100.00"), mxn);
    Money second = Money.of(new BigDecimal("50.00"), mxn);

    assertDoesNotThrow(() -> first.validateCurrency(second));
  }
}
