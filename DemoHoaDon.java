package DO_AN_OOP;
/** Ví dụ gọi thử; thay sản phẩm bằng đối tượng trong QuanLySanPham của dự án. */
public class DemoHoaDon {
    public static void main(String[] args){
        SanPham sp=new SanPham("SP01","Burger",35000,new DanhMuc("DM01","Mon an"));
        QuanLyHoaDon ql=new QuanLyHoaDon();
        HoaDon hd=ql.taoHoaDon("HD001","29/11/2026","KH001","NV001");
        ql.themSanPham("HD001",sp,2); hd.setPhanTramGiam(5); hd.hienThi();
        QuanLyThanhToan qlt=new QuanLyThanhToan();
        ThanhToan giaoDich=qlt.thanhToanTienMat("TT001",hd); // đa hình qua biến lớp cha
        giaoDich.hienThi();
    }
}
