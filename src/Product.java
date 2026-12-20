import java.util.UUID;

public class Product {
  private final String name;
  private final String productID;

  public Product(String name) {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("product name cannot be empty");
    }
    this.name = name;
    this.productID = "PRD-" + UUID.randomUUID().toString();
  }

  public String getProductName() { return name; }

  public String getProductID() { return productID; }
}