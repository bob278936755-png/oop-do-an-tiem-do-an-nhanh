package DO_AN_OOP;

public class HoaDon implements IHienThi {
    private final String maHoaDon;
    private String maKhachHang, maNhanVien;
    private final String ngayLap;
    private final DanhSachChiTietHoaDon chiTiet;

    private double phanTramGiam;
    private String trangThai = "CHUA_THANH_TOAN";

    public HoaDon(String ma, String ngay, String maKH, String maNV) {
        if (ma == null || ma.isBlank()) {
            throw new IllegalArgumentException("Ma hoa don khong hop le.");
        }

        maHoaDon = ma.trim();
        ngayLap = ngay == null ? "" : ngay;
        maKhachHang = maKH;
        maNhanVien = maNV;
        chiTiet = new DanhSachChiTietHoaDon();
    }

    public String getMaHoaDon() {
        return maHoaDon;
    }

    public String getNgayLap() {
        return ngayLap;
    }

    public String getMaKhachHang() {
        return maKhachHang;
    }

    public String getMaNhanVien() {
        return maNhanVien;
    }

    public DanhSachChiTietHoaDon getChiTiet() {
        return chiTiet;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setPhanTramGiam(double p) {
        if (p < 0 || p > 100) {
            throw new IllegalArgumentException("Giam gia 0..100%.");
        }
        phanTramGiam = p;
    }

    public long getTongTien() {
        return chiTiet.tinhTong();
    }

    public long getTienGiam() {
        return Math.round(getTongTien() * phanTramGiam / 100.0);
    }

    public long getThanhToan() {
        return getTongTien() - getTienGiam();
    }

    public void danhDauDaThanhToan() {
        trangThai = "DA_THANH_TOAN";
    }

    // Phương thức có thể được lớp con ghi đè
    public String getLoaiHoaDon() {
        return "Hoa don thong thuong";
    }

    @Override
    public void hienThi() {
        System.out.println("\n===== " + getLoaiHoaDon() + " =====");
        System.out.println("Ma hoa don: " + maHoaDon);
        System.out.println("Ngay lap: " + ngayLap);
        System.out.println("Ma khach hang: " + maKhachHang);
        System.out.println("Ma nhan vien: " + maNhanVien);

        chiTiet.hienThi();

        System.out.printf(
            "Tam tinh: %d | Giam: %d | Thanh toan: %d | %s%n",
            getTongTien(),
            getTienGiam(),
            getThanhToan(),
            trangThai
        );
    }
}