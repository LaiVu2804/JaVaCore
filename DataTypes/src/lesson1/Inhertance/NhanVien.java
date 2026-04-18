package lesson1.Inhertance;

public class NhanVien {

  public String maNV;
  public String ten;
  public double luongCoBan;

  public NhanVien(String ten, double luongCoBan, String maNV) {
    this.ten = ten;
    this.luongCoBan = luongCoBan;
    this.maNV = maNV;
  }

  public String getMaNV() {
    return maNV;
  }

  public void setMaNV(String maNV) {
    this.maNV = maNV;
  }

  public String getTen() {
    return ten;
  }

  public void setTen(String ten) {
    this.ten = ten;
  }

  public double getLuongCoBan() {
    return luongCoBan;
  }

  public void setLuongCoBan(double luongCoBan) {
    this.luongCoBan = luongCoBan;
  }

  public double tinhLuong() {
    return luongCoBan;
  }

  public void ttNV() {
    System.out.println("ten nhan vien: " + ten);
    System.out.println("ma nhan vien: " + maNV);
  }
}
