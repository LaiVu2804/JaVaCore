package OOP.example.Lab07;

public class Order {

  private String id;
  private OrderStatus status;

  public Order(String id, OrderStatus status) {
    this.id = id;
    this.status = status;
  }

  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public OrderStatus getStatus() {
    return status;
  }

  public void setStatus(OrderStatus status) {
    this.status = status;
  }

  public void processOrder(String id, OrderStatus status) {
    class logger {

      public void info() {
        System.out.println("ID don hang: " + id + " || Trang thai: " + status.getDescription());
      }
    }

    logger vu = new logger();
    vu.info();

  }

  class CustomerInfo {

    private String name;
    private String sdt;

    public CustomerInfo(String name, String sdt) {
      this.name = name;
      this.sdt = sdt;
    }

    public void printInfo() {
      System.out.println("ten kh: " + this.name);
      System.out.println("sdt: " + this.sdt);
      System.out.println("Trang thai don: " + status.getDescription() + " || " + status);
    }
  }

  static class DiscountHelper {

    public String calculateDiscount(OrderStatus status) {
      if (status.name().equals("SHIPPED")) {
        return "10%";
      } else if (status.name().equals("DELIVERED") || status.name().equals("CANCELED")) {
        return "0%";
      } else {
        return "5%";
      }
    }
  }
}


