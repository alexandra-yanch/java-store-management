import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class Order {
  private final String orderID;
  private final String userID;
  private final Map<Product, Integer> orderProducts;
  private boolean ifCancelled;

  public Order(String userID) {
    this.orderID = "ORD-" + UUID.randomUUID().toString();
    this.userID = userID;
    this.orderProducts = new HashMap<>();
  }

  public String getOrderID() { return orderID; }
  public String getUserID() { return userID; }
  public Map<Product, Integer> getOrderProducts() {
    return new HashMap<>(orderProducts);
  }

  public void addProduct(Product product, int quantity) {
    if (product == null || quantity <= 0) {
      throw new IllegalArgumentException();
    }
    if (orderProducts.containsKey(product)) {
      orderProducts.put(product, orderProducts.get(product) + quantity);
    } else {
      orderProducts.put(product, quantity);
    }
  }

  public void removeProduct(Product product) { orderProducts.remove(product); }

  public void cancelOrder() { this.ifCancelled = true; }

  public boolean isOrderCancelled() { return ifCancelled; }
}