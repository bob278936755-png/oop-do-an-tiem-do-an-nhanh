
package DO_AN_OOP.src.model;

public class DoAn extends SanPham {
    private String loaiDoAn;
    private String kichCo;

    public DoAn() {
        super();
        this.loaiDoAn = "";
        this.kichCo = "";
    }

    // Constructor sao chep
    public DoAn(DoAn a) {
        super(a);
        this.loaiDoAn = a.loaiDoAn;
        this.kichCo = a.kichCo;
    }

    // Getter va Setter
    public String getLoaiDoAn() {
        return this.loaiDoAn;
    }

    public void setLoaiDoAn(String a) {
        this.loaiDoAn = a;
    }

    public String getKichCo() {
        return this.kichCo;
    }

    public void setKichCo(String a) {
        this.kichCo = a;
    }

    // Nhap thong tin do an
    @Override
    public void nhap() {
        super.nhap();

        System.out.print("Loai do an: ");
        loaiDoAn = sc.nextLine();

        System.out.print("Kich co (S/M/L): ");
        kichCo = sc.nextLine();
    }

    // Danh sach thuoc tinh rieng
    @Override
    public String[] tenThuocTinhRieng() {
        String[] a = new String[2];
        a[0] = "Loai do an";
        a[1] = "Kich co";
        return a;
    }

    // Sua thuoc tinh rieng
    @Override
    public void suaThuocTinhRieng(int viTri) {
        switch (viTri) {
            case 5:
                System.out.print("Loai do an moi: ");
                String loai = sc.nextLine();
                setLoaiDoAn(loai);
                break;

            case 6:
                System.out.print("Kich co moi (S/M/L): ");
                String size = sc.nextLine();
                setKichCo(size);
                break;

            default:
                System.out.println("Lua chon khong hop le");
        }
    }

    // Tinh gia ban: gia goc + 15%
    @Override
    public double tinhGiaBan() {
        return Math.round(getDonGia() * 1.15);
    }

    // Xuat thong tin do an
    @Override
    public void xuat() {
        super.xuat();
        System.out.println(
            " | Loai do an: " + loaiDoAn
            + " | Kich co: " + kichCo
            + " | Gia ban: " + (long) tinhGiaBan()
        );
    }

    // Ghi thong tin vao file
    @Override
    public String toFileString() {
        return "DOAN;" + thuocTinhChung()
                + ";" + loaiDoAn
                + ";" + kichCo;
    }

    // Doc thong tin tu file
    @Override
    public void fromFileString(String dong) {
        String[] p = dong.split(";", -1);

        docPhanChung(p);

        loaiDoAn = p[6];
        kichCo = p[7];
    }
}
