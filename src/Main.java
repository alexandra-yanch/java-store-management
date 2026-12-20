import java.util.HashMap;
import java.util.Map;

public class Main {
  public static void main(String[] args) {
    Address address = new Address("Moscow", "Lenina", 10, 5);
    User user = new User("Ivan Ivanov", address);

    Product apples = new Product("Apples");
    Product milk = new Product("Milk");

    Order order = new Order(user.getUserID());
    order.addProduct(apples, 2);
    order.addProduct(milk, 1);

    Provider provider = new Provider();
    provider.addProduct(apples, 100);
    provider.addProduct(milk, 100);

    Map<Product, Integer> askedProducts = new HashMap<>();
    askedProducts.put(apples, 20);
    askedProducts.put(milk, 20);

    EmployeeManager employeeManager1 = new EmployeeManager();
    EmployeeManager employeeManager2 = new EmployeeManager();
    EmployeeManager employeeManager3 = new EmployeeManager();

    employeeManager1.addStorekeeper(new Storekeeper("Alex", 8));
    employeeManager1.addDeliveryboy(new Deliveryboy("John", 8));

    employeeManager2.addStorekeeper(new Storekeeper("Peter", 10));
    employeeManager2.addDeliveryboy(new Deliveryboy("Mike", 10));

    employeeManager3.addStorekeeper(new Storekeeper("David", 8));
    employeeManager3.addDeliveryboy(new Deliveryboy("Tom", 8));

    Warehouse warehouse1 = new Warehouse(employeeManager1, 9, 18);
    Warehouse warehouse2 = new Warehouse(employeeManager2, 8, 22);
    Warehouse warehouse3 = new Warehouse(employeeManager3, 10, 20);

    Map<Product, Integer> sentProducts1 = provider.sendProducts(askedProducts);
    Map<Product, Integer> sentProducts2 = provider.sendProducts(askedProducts);
    Map<Product, Integer> sentProducts3 = provider.sendProducts(askedProducts);

    sentProducts1.forEach(
        (product, quantity) -> warehouse1.addProduct(product, quantity));

    sentProducts2.forEach(
        (product, quantity) -> warehouse2.addProduct(product, quantity));

    sentProducts3.forEach(
        (product, quantity) -> warehouse3.addProduct(product, quantity));

    WarehouseManager warehouseManager = new WarehouseManager();

    warehouseManager.addWarehouse(warehouse1);
    warehouseManager.addWarehouse(warehouse2);
    warehouseManager.addWarehouse(warehouse3);

    int currHour = 12; // LocalTime.now().getHour()

    Warehouse selectWarehouse =
        warehouseManager.findBestWh(order, user, currHour);

    assert selectWarehouse != null : "no available warehouses";

    if (selectWarehouse == null) {
      System.out.println("no available warehouses");
      return;
    }

    System.out.println("warehouse selected successfully <3");

    boolean orderChecked = selectWarehouse.checkOrder(user, order, false);
    assert orderChecked : "order check failed";

    if (!orderChecked) {
      System.out.println("order cannot be processed");
      return;
    }
    assert order.getOrderProducts().size() == 2
        : "incorrect number of products in order";

    System.out.println("order checked successfully <3");

    int applesBefore = selectWarehouse.getProductQuantity(apples);
    int milkBefore = selectWarehouse.getProductQuantity(milk);

    selectWarehouse.findStorekeeper(order);

    assert selectWarehouse.getProductQuantity(apples) == applesBefore - 2
        : "incorrect apples quantity";

    assert selectWarehouse.getProductQuantity(milk) == milkBefore - 1
        : "incorrect milk quantity";

    System.out.println("order assembled successfully <3");

    selectWarehouse.findDeliveryboy(user, order);

    System.out.println("delivery process finished <3");
  }
}
