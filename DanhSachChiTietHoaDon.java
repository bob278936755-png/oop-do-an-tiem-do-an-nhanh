package DO_AN_OOP;
/** Danh sách chi tiết dùng mảng thường, tự tăng dung lượng. */
public class DanhSachChiTietHoaDon implements IHienThi {
    private ChiTietHoaDon[] ds=new ChiTietHoaDon[10]; 
    private int n;
    public int getSoLuong(){
        return n;
    }
    public ChiTietHoaDon get(int i){
        return i>=0&&i<n?ds[i]:null;
    }
    public ChiTietHoaDon[] getDanhSach(){
        return java.util.Arrays.copyOf(ds,n);
    }
    public void them(ChiTietHoaDon ct){
        if(ct==null)
            throw new IllegalArgumentException("Chi tiet null.");
        for(int i=0;i<n;i++){
            if(ds[i].getSanPham().getMa().equalsIgnoreCase(ct.getSanPham().getMa())){
            ds[i].setSoLuong(ds[i].getSoLuong()+ct.getSoLuong());
            return;
            }
        }
        if(n==ds.length)ds=java.util.Arrays.copyOf(ds,ds.length*2); 
        ds[n++]=ct;
    }
    public long tinhTong(){
        long tong=0;
        for(int i=0;i<n;i++){
            tong+=ds[i].thanhTien();
        }
        return tong;
    }
    @Override public void hienThi(){for(int i=0;i<n;i++)ds[i].hienThi();}
}
