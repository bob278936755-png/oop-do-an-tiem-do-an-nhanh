package DO_AN_OOP;
/** Kho hóa đơn: mảng thuần, không sử dụng ArrayList. */
public class DanhSachHoaDon implements IHienThi {
    private HoaDon[] ds=new HoaDon[20]; 
    private int n;
    public int getSoLuong(){
        return n;
    } 
    public HoaDon get(int i){
        return i>=0&&i<n?ds[i]:null;
    }
    public HoaDon[] getDanhSach(){
        return java.util.Arrays.copyOf(ds,n);
    }
    public HoaDon timTheoMa(String ma){
        if(ma==null)
            return null;
        for(int i=0;i<n;i++)
            if(ds[i].getMaHoaDon().equalsIgnoreCase(ma.trim()))
                return ds[i];
            return null;}
    public void them(HoaDon hd){
        if(hd==null) throw new IllegalArgumentException("Hoa don null.");
        if(timTheoMa(hd.getMaHoaDon())!=null) throw new IllegalArgumentException("Trung ma hoa don.");
        if(n==ds.length)ds=java.util.Arrays.copyOf(ds,ds.length*2);
        ds[n++]=hd;
    }
    public boolean xoa(String ma){
        for(int i=0;i<n;i++)
            if(ds[i].getMaHoaDon().equalsIgnoreCase(ma)){
                System.arraycopy(ds,i+1,ds,i,n-i-1);ds[--n]=null;
                return true;
            }
            return false;}
    @Override public void hienThi(){
        for(int i=0;i<n;i++)ds[i].hienThi();
    }
}
