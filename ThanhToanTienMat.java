package DO_AN_OOP;
public class ThanhToanTienMat extends ThanhToan {
    public ThanhToanTienMat(String ma,HoaDon hd,long tien){
        super(ma,hd,tien);
    }
    @Override public String getPhuongThuc(){
        return "TIEN_MAT";
    }
}
