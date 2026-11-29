package DO_AN_OOP;

public class HoaDonTaiQuay extends HoaDon {

    private String soQuay;

    public HoaDonTaiQuay(
            String ma,
            String ngay,
            String maKH,
            String maNV,
            String soQuay) {

        super(ma, ngay, maKH, maNV);
        this.soQuay = soQuay;
    }

    public String getSoQuay() {
        return soQuay;
    }

    @Override
    public String getLoaiHoaDon() {
        return "Hóa đơn tại quầy";
    }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.println("Số quầy: " + soQuay);
    }
} 
