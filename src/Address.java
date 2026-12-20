import java.util.Random;

public class Address {
  private final String city;
  private final String street;
  private final int houseNum;
  private final int apartNum;
  private final double latitude;
  private final double longitude;

  public Address(String city, String street, int houseNum, int apartNum) {
    if (city == null || city.isBlank()) {
      throw new IllegalArgumentException("city cannot be empty");
    }
    this.city = city;
    if (street == null || street.isBlank()) {
      throw new IllegalArgumentException("street cannot be empty");
    }
    this.street = street;
    if (houseNum <= 0) {
      throw new IllegalArgumentException("house number must be positive");
    }
    this.houseNum = houseNum;
    if (apartNum <= 0) {
      throw new IllegalArgumentException("apartment number must be positive");
    }
    this.apartNum = apartNum;

    Random random = new Random();
    this.latitude = 1 + random.nextDouble() * 99;
    this.longitude = 1 + random.nextDouble() * 99;
  }

  public double getLatitude() { return latitude; }
  public double getLongitude() { return longitude; }
}