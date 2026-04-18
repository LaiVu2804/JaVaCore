package lesson1.Encapsulation;

public class sinhVien {

  private String ten;
  private double diem;
  private String maSV;

  public sinhVien(String ten, String maSV, double diem) {
    this.ten = ten;
    this.maSV = maSV;
    this.diem = diem;
  }

  public String getTen() {
    return ten;
  }

  public void setTen(String ten) {
    this.ten = ten;
  }

  public String getMaSV() {
    return maSV;
  }

  public void setMaSV(String maSV) {
    this.maSV = maSV;
  }

  public double getDiem() {
    return diem;
  }

  public void setDiem(double diem) {
    this.diem = diem;
  }

  public String xepLoai() {
    if (diem >= 8) {
      return "Gioi";
    } else if (diem >= 6.5) {
      return "Kha";
    } else if (diem >= 5) {
      return "Trung binh";
    } else {
      return "Yeu";
    }
  }

  public void xetHK() {
    System.out.println("Ho va ten: " + ten);
    System.out.println("maSV: " + maSV);
    System.out.println("diem: " + diem);
    System.out.println("xepLoai: " + xepLoai());
  }

}
