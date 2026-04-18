package lesson1.Inhertance;

public class nvPartTime extends NhanVien {

  public double hsLuong;

  public nvPartTime(String ten, double luongCoBan, String maNV, double hsLuong) {
    super(ten, luongCoBan, maNV);
    this.hsLuong = hsLuong;
  }

  public double getHsLuong() {
    return hsLuong;
  }

  public void setHsLuong(double hsLuong) {
    this.hsLuong = hsLuong;
  }

  @Override
  public double tinhLuong() {
    return getLuongCoBan() *  hsLuong;
  }

  @Override
  public void ttNV() {
    System.out.println("ten nhan vien: " + ten);
    System.out.println("ma nhan vien: " + maNV);
  }
}
