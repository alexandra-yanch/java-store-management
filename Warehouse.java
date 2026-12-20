import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class Warehouse {
  private final Map<Product, Integer> WhProducts;
  private final EmployeeManager employeeManager;
  private final double latitude;
  private final double longitude;
  private final int openTime;
  private final int closeTime;

  public Warehouse(EmployeeManager employeeManager, int openTime,
                   int closeTime) {
    this.WhProducts = new HashMap<>();
    this.employeeManager = employeeManager;

    Random random = new Random();
    this.latitude = 1 + random.nextDouble() * 99;
    this.longitude = 1 + random.nextDouble() * 99;

    if (openTime < 0 || closeTime < 0 || openTime > 23 || closeTime > 23) {
      throw new IllegalArgumentException("invalid warehouse working hours");
    }
    this.openTime = openTime;
    this.closeTime = closeTime;
  }

  public int getProductQuantity(Product product) {
    return WhProducts.getOrDefault(product, 0);
  }

  public boolean isProductAvailable(Product product, int quantity) {
    return WhProducts.getOrDefault(product, 0) >= quantity;
  }

  public double getLatitude() { return latitude; }
  public double getLongitude() { return longitude; }

  public boolean checkOrder(User user, Order order, boolean cancelOrder) {
    if (user == null || order == null) {
      throw new IllegalArgumentException("user or order cannot be empty");
    }
    boolean allProductsAvail = true;
    for (Map.Entry<Product, Integer> entry :
         order.getOrderProducts().entrySet()) {
      Product product = entry.getKey();
      int requestedQuantity = entry.getValue();
      if (!isProductAvailable(product, requestedQuantity)) {
        int availQuantity = WhProducts.getOrDefault(product, 0);
        user.notifyUser("insufficient quantity of " + product.getProductName() +
                        ". Requested: " + requestedQuantity +
                        ", available: " + availQuantity);
        allProductsAvail = false;
        if (!cancelOrder) {
          order.removeProduct(product);
        }
      }
    }
    if (!allProductsAvail && cancelOrder) {
      order.cancelOrder();
      return false;
    }
    return !order.getOrderProducts().isEmpty();
  }

  public void removeProductsWh(Order order) {
    if (order == null || order.isOrderCancelled()) {
      throw new IllegalArgumentException("order is empty or cancelled");
    }
    for (Map.Entry<Product, Integer> entry :
         order.getOrderProducts().entrySet()) {
      Product product = entry.getKey();
      int quantity = entry.getValue();
      int availQuantity = WhProducts.getOrDefault(product, 0);
      if (quantity > availQuantity) {
        throw new IllegalArgumentException("insufficient product quantity");
      }
      int remainQuantity = availQuantity - quantity;
      if (remainQuantity == 0) {
        WhProducts.remove(product);
      } else {
        WhProducts.put(product, remainQuantity);
      }
    }
  }

  public boolean hasAvailStorekeeper(int timeNeeded) {
    return employeeManager.getAvailStorekeeper(timeNeeded) != null;
  }

  public boolean hasAvailDeliveryboy(int timeNeeded) {
    return employeeManager.getAvailDeliveryboy(timeNeeded) != null;
  }

  public void findStorekeeper(Order order) {
    int makingTime = calculateProcessTime(order);
    Storekeeper storekeeper = employeeManager.getAvailStorekeeper(makingTime);
    if (storekeeper == null) {
      throw new IllegalStateException("no available storekeeper");
    }
    storekeeper.makeOrder(order, this);
  }

  public void findDeliveryboy(User user, Order order) {
    Deliveryboy deliveryboy = getAvailDeliveryboy(user);
    if (deliveryboy == null) {
      throw new IllegalStateException("no available deliveryboy");
    }
    deliveryboy.deliverOrder(user, order, this);
  }

  public void addProduct(Product product, int quantity) {
    if (product == null || quantity <= 0) {
      throw new IllegalArgumentException(
          "product or quantity cannot be empty or 0");
    }
    WhProducts.put(product, WhProducts.getOrDefault(product, 0) + quantity);
  }

  public int calculateProcessTime(Order order) {
    if (order == null) {
      throw new IllegalArgumentException("order cannot be empty");
    }
    int totalProducts = order.getOrderProducts().size();
    return totalProducts * 45;
  }

  public boolean isWhOpen(int currTime) {
    return currTime >= openTime && currTime < closeTime;
  }

  public Storekeeper getAvailStorekeeper(int timeNeeded) {
    return employeeManager.getAvailStorekeeper(timeNeeded);
  }

  public Deliveryboy getAvailDeliveryboy(User user) {
    Deliveryboy deliveryboy = employeeManager.getAvailDeliveryboy(0);
    if (deliveryboy == null) {
      return null;
    }
    int deliveryTime = (int)deliveryboy.getDeliveryTime(user, this);
    return employeeManager.getAvailDeliveryboy(deliveryTime);
  }

  public boolean canMakeOrder(Order order) {
    if (order == null) {
      throw new IllegalArgumentException("order cannot be empty");
    }
    for (Map.Entry<Product, Integer> entry :
         order.getOrderProducts().entrySet()) {
      Product product = entry.getKey();
      int quantity = entry.getValue();
      if (!isProductAvailable(product, quantity)) {
        return false;
      }
    }
    return true;
  }
}