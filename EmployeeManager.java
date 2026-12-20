import java.util.ArrayList;
import java.util.List;

public class EmployeeManager {
  private final List<Deliveryboy> deliveryboys;
  private final List<Storekeeper> storekeepers;

  public EmployeeManager() {
    this.deliveryboys = new ArrayList<>();
    this.storekeepers = new ArrayList<>();
  }

  public void addDeliveryboy(Deliveryboy deliveryboy) {
    if (deliveryboy == null) {
      throw new IllegalArgumentException();
    }
    deliveryboys.add(deliveryboy);
  }

  public void addStorekeeper(Storekeeper storekeeper) {
    if (storekeeper == null) {
      throw new IllegalArgumentException();
    }
    storekeepers.add(storekeeper);
  }

  public Storekeeper getAvailStorekeeper(int timeNeeded) {
    for (Storekeeper storekeeper : storekeepers) {
      if (storekeeper.getShiftTime() * 3600 >= timeNeeded) {
        return storekeeper;
      }
    }
    return null;
  }

  public Deliveryboy getAvailDeliveryboy(int timeNeeded) {
    for (Deliveryboy deliveryboy : deliveryboys) {
      if (deliveryboy.getShiftTime() * 3600 >= timeNeeded) {
        return deliveryboy;
      }
    }
    return null;
  }
}
