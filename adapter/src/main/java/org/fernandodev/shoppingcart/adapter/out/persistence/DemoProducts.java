package org.fernandodev.shoppingcart.adapter.out.persistence;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.List;
import java.util.UUID;
import org.fernandodev.shoppingcart.model.Money;
import org.fernandodev.shoppingcart.model.product.Product;
import org.fernandodev.shoppingcart.model.product.ProductId;
import org.fernandodev.shoppingcart.model.product.ProductStatus;

public final class DemoProducts {
  private static final Currency MXN = Currency.getInstance("MXN");
  private static final Currency USD = Currency.getInstance("USD");

  public static final Product PLASTIC_SHEETING =
      new Product(
          new ProductId(UUID.fromString("1eeca25f-665a-4836-98c5-59e17be797e7")),
          "Plastic Sheeting",
          Money.of(BigDecimal.valueOf(45), MXN),
          "Clear plastic sheeting, tear-resistant, tough, and durable",
          55,
          ProductStatus.ACTIVE);

  public static final Product COMPUTER_MONITOR =
      new Product(
          new ProductId(UUID.fromString("8a066457-1115-4a29-9a5b-94143de91840")),
          "27-Inch Curved Computer Monitor",
          Money.of(BigDecimal.valueOf(159.99), MXN),
          "Enjoy big, bold and stunning panoramic views",
          24,
          ProductStatus.ACTIVE);

  public static final Product MONITOR_DESK_MOUNT =
      new Product(
          new ProductId(UUID.fromString("a7574e05-4d10-4f86-8059-f35133def896")),
          "Dual Monitor Desk Mount",
          Money.of(BigDecimal.valueOf(135.50), MXN),
          "Ultra wide and longer arm fits most monitors",
          75,
          ProductStatus.ACTIVE);

  public static final Product LED_LIGHTS =
      new Product(
          new ProductId(UUID.fromString("7e8010d0-e13f-49f7-8c26-20a33c08f338")),
          "50ft Led Lights",
          Money.of(BigDecimal.valueOf(168.50), MXN),
          "Enough lights to decorate an entire room",
          35,
          ProductStatus.ACTIVE);

  public static final List<Product> DEMO_PRODUCTS =
      List.of(PLASTIC_SHEETING, COMPUTER_MONITOR, MONITOR_DESK_MOUNT, LED_LIGHTS);
}
