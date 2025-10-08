package QuanLyNhanVien;

public class NhanVienKyThuat extends NhanVien{
    private int soGioLamViec;
    private double tienCongTheoGio;
    public NhanVienKyThuat(String hoTen, int tuoi, int soGioLamViec, double tienCongTheoGio) {
        super(hoTen, tuoi);
        this.soGioLamViec = soGioLamViec;
        this.tienCongTheoGio = tienCongTheoGio;
    }

    @Override
    public double tinhLuong() {
        return soGioLamViec * tienCongTheoGio;
    }
}
