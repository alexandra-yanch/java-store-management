public class Storekeeper extends Employee {

  public Storekeeper(String name, int shiftTime) { super(name, shiftTime); }

  public String getStorekeeperID() { return getEmployeeID(); }

  public void makeOrder(Order order, Warehouse warehouse) {
    if (order == null || warehouse == null) {
      throw new IllegalArgumentException("order or warehouse cannot be empty");
    }
    if (order.isOrderCancelled()) {
      throw new IllegalArgumentException("cannot make cancelled order");
    }
    warehouse.removeProductsWh(order);
    int allProducts = order.getOrderProducts().size();
    long makingTime = allProducts * 45L;
    try {
      Thread.sleep(makingTime * 1000);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      throw new IllegalStateException("order making was stopped", e);
    }
  }
}
