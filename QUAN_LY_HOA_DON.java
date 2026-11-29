package DO_AN_OOP;
/** Nghiệp vụ tạo và quản lý hóa đơn. */
public class QUAN_LY_HOA_DON {
    private final DanhSachHoaDon ds;
    public QUAN_LY_HOA_DON(){
        this(new DanhSachHoaDon());
    }
    public QUAN_LY_HOA_DON(DanhSachHoaDon ds){
        this.ds=ds;
    }
    public DanhSachHoaDon getDanhSach(){
        return ds;
    }
    public HoaDon taoHoaDon(String ma,String ngay,String maKH,String maNV){
        HoaDon h=new HoaDon(ma,ngay,maKH,maNV);
        ds.them(h);
        return h;
    }
    public void themSanPham(String maHD,SanPham sp,int sl){
        HoaDon h=ds.timTheoMa(maHD);
        if(h==null)
            throw new IllegalArgumentException("Không tìm thấy hóa đơn.");
        if("DA_THANH_TOAN".equals(h.getTrangThai()))
            throw new IllegalStateException("Hóa đơn đã thanh toán.");
        h.getChiTiet().them(new ChiTietHoaDon(sp,sl));
    }
    public HoaDon tim(String ma){
        return ds.timTheoMa(ma);
    }
    public boolean xoa(String ma){
        return ds.xoa(ma);}

    public HoaDonTaiQuay taoHoaDonTaiQuay(
        String ma,
        String ngay,
        String maKH,
        String maNV,
        String soQuay) {

    HoaDonTaiQuay hd = new HoaDonTaiQuay(
        ma, ngay, maKH, maNV, soQuay
    );

    ds.them(hd);
    return hd;
}

public HoaDonOnline taoHoaDonOnline(
        String ma,
        String ngay,
        String maKH,
        String maNV,
        String maDonHang,
        String diaChi) {

    HoaDonOnline hd = new HoaDonOnline(
        ma, ngay, maKH, maNV, maDonHang, diaChi
    );

    ds.them(hd);
    return hd;
}

}
