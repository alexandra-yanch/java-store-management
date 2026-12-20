import java.util.UUID;

public abstract class Employee {
  private final String name;
  private final String employeeID;
  private final int shiftTime;

  public Employee(String name, int shiftTime) {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("your name cannot be empty");
    }
    this.name = name;
    this.employeeID = "EMP-" + UUID.randomUUID().toString();
    if (shiftTime <= 0) {
      throw new IllegalArgumentException("shift must be positive");
    }
    this.shiftTime = shiftTime;
  }

  public String getEmployeeName() { return name; }
  public String getEmployeeID() { return employeeID; }
  public int getShiftTime() { return shiftTime; }
}
