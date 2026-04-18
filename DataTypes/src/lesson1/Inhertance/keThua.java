package lesson1.Inhertance;

public class keThua {

  public static void main(String[] args) {
    nvPartTime nvPartTime = new nvPartTime("LaiHoangVu", 10, "SV687887", 0.5);
    nvFullTime nvFullTime = new nvFullTime("LaiHoangKien", 11, "SV687875", 8);

    nvPartTime.ttNV();
    System.out.println("Luong nvPartTime: " + nvPartTime.tinhLuong());
    System.out.println();
    nvFullTime.ttNV();
    System.out.println("Luong nvPartTime: " + nvFullTime.tinhLuong());


  }
}
