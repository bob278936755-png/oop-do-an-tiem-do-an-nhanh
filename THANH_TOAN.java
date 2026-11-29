package DO_AN_OOP;
/** Lớp cha trừu tượng: các hình thức thanh toán thực hiện khác nhau (đa hình). */
public abstract class THANH_TOAN implements IHienThi {
    protected final String maThanhToan; 
    protected final HoaDon hoaDon;
    protected final long soTien;
    protected String trangThai="THANH_CONG";
    public ThanhToan(String ma,HoaDon hd,long tien){
        if(hd==null||tien<0)throw new IllegalArgumentException("Thông tin thanh toán không hợp lệ.");
        maThanhToan=ma;
        hoaDon=hd;
        soTien=tien;
    }
    public abstract String getPhuongThuc();
    public String getMaThanhToan(){
        return maThanhToan;
    } 
    public long getSoTien(){
        return soTien;
    }
    @Override public void hienThi(){
        System.out.println(maThanhToan+" | "+hoaDon.getMaHoaDon()+" | "+getPhuongThuc()+" | "+soTien+" | "+trangThai);}
}
