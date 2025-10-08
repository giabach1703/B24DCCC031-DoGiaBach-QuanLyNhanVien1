package QuanLyNhanVien;

public abstract class NhanVien {
    protected String hoTen;
    protected int tuoi;
    protected double luongCoBan;

    public NhanVien(String hoTen, int tuoi) {
        this.hoTen = hoTen;
        this.tuoi = tuoi;
        this.luongCoBan = 0;
    }

    public abstract double tinhLuong();

    @Override
    public String toString() {
        return "Ho ten: " + hoTen + ", Tuoi: " + tuoi + ", Luong: " + tinhLuong();
    }
}
