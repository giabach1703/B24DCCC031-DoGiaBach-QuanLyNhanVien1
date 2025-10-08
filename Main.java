package QuanLyNhanVien;

public class Main {
    public static void main(String[] argsr) {
        NhanVienVanPhong nv1 = new NhanVienVanPhong("Bach", 20, 22, 1000000);
        nv1.tinhLuong();
        System.out.println(nv1);

        NhanVienKyThuat nv2 = new NhanVienKyThuat("Minh", 25, 160, 100000);
        nv2.tinhLuong();
        System.out.println(nv2);
    }
}
