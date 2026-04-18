package OOP.example.Lab07;

public class video93 {

  public static void main(String[] args) {

    //anonymous class ( lớp vô danh )
    Runnable task = new Runnable() {
      @Override
      public void run() {

        OrderStatus myStatus = OrderStatus.CANCELLED;

        Order myOrder = new Order("BO11", myStatus);
        Order.CustomerInfo data = myOrder.new CustomerInfo("LaiHoangVu", "0877578401");
        myOrder.processOrder("BO11", myStatus);
        data.printInfo();

        Order.DiscountHelper od = new Order.DiscountHelper();
        System.out.println("Chiết khấu áp dụng: " + od.calculateDiscount(myStatus));

        System.out.println("Đơn hàng: " + myOrder.getId() + " || đang được xử lý ở trạng thái: "
            + myStatus.getDescription());
      }
    };
    task.run();

  }

}
