package DO_AN_OOP;
/** Một dòng sản phẩm thuộc hóa đơn. */
public class ChiTietHoaDon implements IHienThi {
    private SanPham sanPham;
    private int soLuong;
    private long donGia;
    public ChiTietHoaDon(SanPham sanPham, int soLuong) {
        if(sanPham==null || soLuong<=0) 
            throw new IllegalArgumentException("San pham hoac so luong khong hop le.");
        this.sanPham=sanPham; 
        this.soLuong=soLuong; 
        this.donGia=sanPham.getGiaBan();
    }
    public SanPham getSanPham(){
        return sanPham;
    }
    public int getSoLuong(){
        return soLuong;
    }
    public long getDonGia(){
        return donGia;
    }
    public long thanhTien(){
        return donGia*soLuong;
    }
    public void setSoLuong(int sl){
        if(sl<=0)
            throw new IllegalArgumentException("So luong phai > 0.");
        soLuong=sl;
    }
    @Override public void hienThi(){
        System.out.printf("%-8s %-24s %5d %12d %12d%n",sanPham.getMa(),sanPham.getTen(),soLuong,donGia,thanhTien());}
}
