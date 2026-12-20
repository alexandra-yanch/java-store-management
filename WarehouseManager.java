import java.util.ArrayList;
import java.util.List;

public class WarehouseManager {
  private final List<Warehouse> warehouses;

  public WarehouseManager() { this.warehouses = new ArrayList<>(); }

  public void addWarehouse(Warehouse warehouse) {
    if (warehouse == null) {
      throw new IllegalArgumentException("warehouse cannot be empty");
    }
    warehouses.add(warehouse);
  }

  public Warehouse findBestWh(Order order, User user, int currentHour) {
    if (order == null || user == null) {
      throw new IllegalArgumentException("order or user cannot be empty");
    }
    Warehouse bestWh = null;
    long minTime = Long.MAX_VALUE;
    for (Warehouse warehouse : warehouses) {
      if (!warehouse.isWhOpen(currentHour)) {
        continue;
      }
      int makingTime = warehouse.calculateProcessTime(order);
      if (warehouse.getAvailStorekeeper(makingTime) == null) {
        continue;
      }
      Deliveryboy deliveryboy = warehouse.getAvailDeliveryboy(user);
      if (deliveryboy == null) {
        continue;
      }
      long deliveryTime = deliveryboy.getDeliveryTime(user, warehouse);
      long totalTime = makingTime + deliveryTime;
      if (totalTime < minTime) {
        minTime = totalTime;
        bestWh = warehouse;
      }
    }
    return bestWh;
  }
}