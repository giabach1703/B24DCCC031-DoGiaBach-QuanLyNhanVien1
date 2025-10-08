package QuanLyNhanVien;

public class NhanVienVanPhong extends NhanVien{
    private int soNgayLamViec;
    private double luongMoiNgay;
    public NhanVienVanPhong(String hoTen, int tuoi, int soNgayLamViec, double luongMoiNgay) {
        super(hoTen, tuoi);
        this.soNgayLamViec = soNgayLamViec;
        this.luongMoiNgay = luongMoiNgay;
    }

    @Override
    public double tinhLuong() {
        return soNgayLamViec * luongMoiNgay;
    }
}
