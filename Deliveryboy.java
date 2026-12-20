import java.util.Random;

public class Deliveryboy extends Employee {
  private int penalty;
  private final Random random = new Random();

  public Deliveryboy(String name, int shiftTime) { super(name, shiftTime); }

  public String getDeliveryboyID() { return getEmployeeID(); }

  public double getDistance(User user, Warehouse warehouse) {
    if (user == null || warehouse == null) {
      throw new IllegalArgumentException("user or warehouse cannot be empty");
    }
    double latiDiff =
        user.getUserAddress().getLatitude() - warehouse.getLatitude();
    double longiDiff =
        user.getUserAddress().getLongitude() - warehouse.getLongitude();
    return Math.sqrt(Math.pow(latiDiff, 2) + Math.pow(longiDiff, 2));
  }

  public boolean ifCame() { return random.nextBoolean(); }

  public int getPenalty() { return penalty; }

  public long getDeliveryTime(User user, Warehouse warehouse) {
    double distance = getDistance(user, warehouse);
    long travelTime = (long)(distance * 30);
    long exitTime = 60;
    return travelTime + exitTime;
  }

  public void deliverOrder(User user, Order order, Warehouse warehouse) {
    if (user == null || order == null || warehouse == null) {
      throw new IllegalArgumentException(
          "user, order or warehouse cannot be empty");
    }
    if (order.isOrderCancelled()) {
      throw new IllegalArgumentException("cannot deliver cancelled order");
    }
    if (!ifCame()) {
      penalty += 10000;
      user.notifyUser("deliveryboy didnt show up");
      return;
    }
    long deliveryTime = getDeliveryTime(user, warehouse);
    try {
      Thread.sleep(deliveryTime * 1000);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      throw new IllegalStateException("delivery was stopped", e);
    }
    user.notifyUser("your order has been delivered <3");
  }
}