import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class Provider {
  private final String providerID;
  private final Map<Product, Integer> providerProducts;

  public Provider() {
    this.providerID = "PRV-" + UUID.randomUUID().toString();
    this.providerProducts = new HashMap<Product, Integer>();
  }

  public String getProviderID() { return providerID; }

  public void addProduct(Product product, int quantity) {
    if (product == null || quantity <= 0) {
      throw new IllegalArgumentException();
    }
    if (providerProducts.containsKey(product)) {
      providerProducts.put(product, providerProducts.get(product) + quantity);
    } else {
      providerProducts.put(product, quantity);
    }
  }

  public Map<Product, Integer>
  sendProducts(Map<Product, Integer> askedProducts) {
    Map<Product, Integer> sentProducts = new HashMap<>();
    for (Map.Entry<Product, Integer> entry : askedProducts.entrySet()) {
      Product product = entry.getKey();
      int askedQuantity = entry.getValue();
      if (providerProducts.containsKey(product)) {
        int availQuantity = providerProducts.get(product);
        int sentQuantity = Math.min(askedQuantity, availQuantity);
        if (sentQuantity > 0) {
          sentProducts.put(product, sentQuantity);
          providerProducts.put(product, availQuantity - sentQuantity);
        }
      }
    }
    return sentProducts;
  }
}
