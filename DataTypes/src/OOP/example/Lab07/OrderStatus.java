package OOP.example.Lab07;

public enum OrderStatus {
  PENDING("Chờ xác nhận"),
  SHIPPED("Đang giao hàng"),
  DELIVERED("Đã giao"),
  CANCELLED("Đã huỷ");

  private final String description;

  OrderStatus(String description) {
    this.description = description;
  }

  public String getDescription() {
    return description;
  }

  public boolean hasFinal() {
    if (this == CANCELLED || this == DELIVERED) {
      return true;
    } else {
      System.out.println("Trang thai khong hop le !");
      return false;
    }
  }
}
