package lesson1.Inhertance;

public class nvFullTime extends NhanVien{

  public double soGioLam;

  public nvFullTime(String ten, double luongCoBan, String maNV, double soGioLam) {
    super(ten, luongCoBan, maNV);
    this.soGioLam = soGioLam;
  }

  public double getSoGioLam() {
    return soGioLam;
  }

  public void setSoGioLam(double soGioLam) {
    this.soGioLam = soGioLam;
  }

  @Override
  public double tinhLuong() {
    return getLuongCoBan() * soGioLam;
  }

  @Override
  public void ttNV() {
    System.out.println("ten nhan vien: " + ten);
    System.out.println("ma nhan vien: " + maNV);
  }
}
