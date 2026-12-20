import java.util.UUID;

public class User {
  private final String fullName;
  private final String userID;
  private final Address address;

  public User(String fullName, Address address) {
    if (fullName == null || fullName.isBlank()) {
      throw new IllegalArgumentException("your name cannot be empty");
    }
    this.fullName = fullName;
    this.userID = "USR-" + UUID.randomUUID().toString();
    if (address == null) {
      throw new IllegalArgumentException("address cannot be empty");
    }
    this.address = address;
  }

  public String getUserFullName() { return fullName; }

  public String getUserID() { return userID; }

  public Address getUserAddress() { return address; }

  public void notifyUser(String message) { System.out.println(message); }
}