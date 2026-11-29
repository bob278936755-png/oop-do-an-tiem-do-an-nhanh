package DO_AN_OOP;

public class HoaDonOnline extends HoaDon {

    private String maDonHang;
    private String diaChiGiaoHang;

    public HoaDonOnline(
            String ma,
            String ngay,
            String maKH,
            String maNV,
            String maDonHang,
            String diaChiGiaoHang) {

        super(ma, ngay, maKH, maNV);

        this.maDonHang = maDonHang;
        this.diaChiGiaoHang = diaChiGiaoHang;
    }

    public String getMaDonHang() {
        return maDonHang;
    }

    public String getDiaChiGiaoHang() {
        return diaChiGiaoHang;
    }

    @Override
    public String getLoaiHoaDon() {
        return "Hóa đơn online";
    }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.println("Mã đơn hàng: " + maDonHang);
        System.out.println("Địa chỉ giao hàng: " + diaChiGiaoHang);
    }
}