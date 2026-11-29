package DO_AN_OOP;
public class ThanhToanThe extends ThanhToan {
    private final String maGiaoDich;
    public ThanhToanThe(String ma,HoaDon hd,long tien,String maGiaoDich){
        super(ma,hd,tien);
        this.maGiaoDich=maGiaoDich;
    }
    @Override public String getPhuongThuc(){
        return "THE/CHUYEN_KHOAN";
    }
    @Override public void hienThi(){
        super.hienThi();
        System.out.println("Mã giao dịch: "+maGiaoDich);
    }
}
