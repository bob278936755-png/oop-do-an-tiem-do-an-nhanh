
package DO_AN_OOP.src.model;

public class DoUong extends SanPham {
    private String loaiDoUong;
    private String kichCo;

    public DoUong() {
        super();
        this.loaiDoUong = "";
        this.kichCo = "";
    }

    // Constructor sao chep
    public DoUong(DoUong a) {
        super(a);
        this.loaiDoUong = a.loaiDoUong;
        this.kichCo = a.kichCo;
    }

    // Getter va Setter
    public String getLoaiDoUong() {
        return loaiDoUong;
    }

    public void setLoaiDoUong(String a) {
        this.loaiDoUong = a;
    }

    public String getKichCo() {
        return kichCo;
    }

    public void setKichCo(String a) {
        this.kichCo = a;
    }

    // Nhap thong tin do uong
    @Override
    public void nhap() {
        super.nhap();

        System.out.print("Loai do uong: ");
        loaiDoUong = sc.nextLine();

        System.out.print("Kich co (S/M/L): ");
        kichCo = sc.nextLine();
    }

    // Danh sach thuoc tinh rieng
    @Override
    public String[] tenThuocTinhRieng() {
        return new String[] {
            "Loai do uong",
            "Kich co"
        };
    }

    // Sua thuoc tinh rieng
    @Override
    public void suaThuocTinhRieng(int viTri) {
        switch (viTri) {
            case 5:
                System.out.print("Loai do uong moi: ");
                loaiDoUong = sc.nextLine();
                break;

            case 6:
                System.out.print("Kich co moi (S/M/L): ");
                kichCo = sc.nextLine();
                break;

            default:
                System.out.println("Lua chon khong hop le!");
        }
    }

    // Tinh gia ban: gia goc + 10%
    @Override
    public double tinhGiaBan() {
        return Math.round(getDonGia() * 1.1);
    }

    // Xuat thong tin do uong
    @Override
    public void xuat() {
        super.xuat();
        System.out.println(
            " | Loai do uong: " + loaiDoUong
            + " | Kich co: " + kichCo
            + " | Gia ban: " + (long) tinhGiaBan()
        );
    }

    // Ghi thong tin vao file
    @Override
    public String toFileString() {
        return "DOUONG;" + thuocTinhChung()
                + ";" + loaiDoUong
                + ";" + kichCo;
    }

    // Doc thong tin tu file
    @Override
    public void fromFileString(String dong) {
        String[] p = dong.split(";", -1);

        docPhanChung(p);

        loaiDoUong = p[6];
        kichCo = p[7];
    }
}
