
package DO_AN_OOP.src.danhsach;

import DO_AN_OOP.interfaces.IFile;
import DO_AN_OOP.interfaces.IQuanLy;
import DO_AN_OOP.src.model.DoAn;
import DO_AN_OOP.src.model.DoUong;
import DO_AN_OOP.src.model.SanPham;

import java.io.*;
import java.util.*;

public class DanhSachSanPham implements IQuanLy<SanPham>, IFile {

    Scanner sc = new Scanner(System.in);
    private SanPham[] danhSach;
    private int soLuong;

    public DanhSachSanPham() {
        danhSach = new SanPham[10];
        soLuong = 0;
    }

    public int getSoLuong() {
        return soLuong;
    }

    // Them san pham, kiem tra trung ma
    @Override
    public void them(SanPham sp) {
        if (timTheoMa(sp.getMaSP()) != null) {
            System.out.println("Ma san pham " + sp.getMaSP()
                    + " da ton tai, khong them!");
            return;
        }

        if (soLuong == danhSach.length) {
            danhSach = Arrays.copyOf(danhSach, danhSach.length * 2);
        }

        danhSach[soLuong] = sp;
        soLuong++;
    }

    // Tao san pham theo loai
    public SanPham taoSanPham() {
        System.out.println("Loai san pham:");
        System.out.println("1. Do an");
        System.out.println("2. Do uong");
        System.out.print("Chon: ");

        int loai = sc.nextInt();
        sc.nextLine();

        while (loai != 1 && loai != 2) {
            System.out.println("Chi duoc nhap 1 hoac 2!");
            System.out.print("Chon: ");
            loai = sc.nextInt();
            sc.nextLine();
        }

        SanPham sp;

        if (loai == 1) {
            sp = new DoAn();
        } else {
            sp = new DoUong();
        }

        sp.nhap();

        while (timTheoMa(sp.getMaSP()) != null) {
            System.out.println("Ma san pham da ton tai, nhap lai!");
            sp.nhap();
        }

        return sp;
    }

    // Nhap danh sach N san pham
    @Override
    public void nhapN() {
        if (soLuong > 0) {
            System.out.println("Dang co " + soLuong
                    + " san pham, neu nhap moi se xoa het");
            System.out.println("Ban co muon xoa? Nhap 1 xac nhan, 2 de huy");

            int t = sc.nextInt();
            sc.nextLine();

            if (t != 1) {
                System.out.println("Da huy!");
                return;
            }
        }

        danhSach = new SanPham[10];
        soLuong = 0;

        System.out.print("Ban muon nhap bao nhieu san pham? n = ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("--- Nhap san pham thu " + (i + 1) + " ---");
            them(taoSanPham());
        }
    }

    // Them K san pham
    @Override
    public void themK() {
        System.out.print("Nhap k san pham muon them: ");
        int k = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < k; i++) {
            System.out.println("--- San pham them thu " + (i + 1) + " ---");
            them(taoSanPham());
        }
    }

    // Xuat danh sach
    @Override
    public void xuat() {
        if (soLuong == 0) {
            System.out.println("Danh sach san pham rong!");
            return;
        }

        for (int i = 0; i < soLuong; i++) {
            System.out.print((i + 1) + ". ");
            danhSach[i].xuat();
        }
    }

    // Tim san pham theo ma
    @Override
    public SanPham timTheoMa(String ma) {
        int vt = timViTri(ma);

        if (vt == -1) {
            return null;
        }

        return danhSach[vt];
    }

    // Tim vi tri theo ma
    private int timViTri(String ma) {
        for (int i = 0; i < soLuong; i++) {
            if (danhSach[i].getMaSP().equals(ma)) {
                return i;
            }
        }

        return -1;
    }

    // Sua san pham
    @Override
    public void suaTheoMa(String ma) {
        SanPham sp = timTheoMa(ma);

        if (sp == null) {
            System.out.println("San pham khong ton tai!");
            return;
        }

        System.out.println("Thong tin san pham:");
        sp.xuat();

        String[] rieng = sp.tenThuocTinhRieng();

        System.out.println("1. Ten san pham");
        System.out.println("2. So luong ton");
        System.out.println("3. Don gia");
        System.out.println("4. Don vi tinh");
        System.out.println("5. " + rieng[0]);
        System.out.println("6. " + rieng[1]);
        System.out.print("Lua chon cua ban: ");

        int opt = sc.nextInt();
        sc.nextLine();

        switch (opt) {
            case 1:
                System.out.print("Ten san pham moi: ");
                sp.setTenSP(sc.nextLine());
                break;

            case 2:
                System.out.print("So luong ton moi: ");
                sp.setSoLuongTon(sc.nextInt());
                sc.nextLine();
                break;

            case 3:
                System.out.print("Don gia moi: ");
                sp.setDonGia(sc.nextDouble());
                sc.nextLine();
                break;

            case 4:
                System.out.print("Don vi tinh moi: ");
                sp.setDonViTinh(sc.nextLine());
                break;

            default:
                if (opt > 4 && opt < 7) {
                    sp.suaThuocTinhRieng(opt);
                } else {
                    System.out.println("Lua chon khong hop le!");
                }
        }
    }

    // Xoa san pham theo ma
    @Override
    public boolean xoaTheoMa(String ma) {
        int idx = timViTri(ma);

        if (idx == -1) {
            return false;
        }

        for (int i = idx; i < soLuong - 1; i++) {
            danhSach[i] = danhSach[i + 1];
        }

        danhSach[soLuong - 1] = null;
        soLuong--;

        return true;
    }

    // Tim kiem theo ten
    public DanhSachSanPham timTheoTen(String tuKhoa) {
        DanhSachSanPham kq = new DanhSachSanPham();

        for (int i = 0; i < soLuong; i++) {
            if (danhSach[i].getTenSP().toLowerCase()
                    .contains(tuKhoa.toLowerCase())) {
                kq.them(danhSach[i]);
            }
        }

        return kq;
    }

    // Tim kiem theo khoang gia
    public DanhSachSanPham timTheoKhoangGia(double min, double max) {
        DanhSachSanPham kq = new DanhSachSanPham();

        for (int i = 0; i < soLuong; i++) {
            double g = danhSach[i].tinhGiaBan();

            if (g >= min && g <= max) {
                kq.them(danhSach[i]);
            }
        }

        return kq;
    }

    // Menu tim kiem
    @Override
    public void timKiem() {
        System.out.println("1. Ma (chinh xac)");
        System.out.println("2. Ten (gan dung)");
        System.out.println("3. Khoang gia ban");
        System.out.println("0. Thoat");
        System.out.print("Chon: ");

        int opt = sc.nextInt();
        sc.nextLine();

        DanhSachSanPham kq = new DanhSachSanPham();

        switch (opt) {
            case 1:
                System.out.print("Ma: ");
                SanPham sp = timTheoMa(sc.nextLine());

                if (sp != null) {
                    kq.them(sp);
                }
                break;

            case 2:
                System.out.print("Tu khoa: ");
                kq = timTheoTen(sc.nextLine());
                break;

            case 3:
                System.out.print("Gia tu: ");
                double a = sc.nextDouble();
                sc.nextLine();

                System.out.print("Gia den: ");
                double b = sc.nextDouble();
                sc.nextLine();

                kq = timTheoKhoangGia(a, b);
                break;

            default:
                System.out.println("Lua chon khong hop le!");
                return;
        }

        if (kq.getSoLuong() == 0) {
            System.out.println("Khong tim thay!");
        } else {
            kq.xuat();
        }
    }

    // Thong ke san pham
    @Override
    public void thongKe() {
        if (soLuong == 0) {
            System.out.println("Danh sach san pham rong!");
            return;
        }

        System.out.println("===== THONG KE SAN PHAM =====");
        System.out.println("1. Ton kho theo loai san pham");
        System.out.println("2. San pham theo khoang gia ban");
        System.out.println("0. Quay lai");
        System.out.print("Chon: ");

        int opt = sc.nextInt();
        sc.nextLine();

        switch (opt) {
            case 1:
                thongKeTonKhoTheoLoaiSanPham();
                break;

            case 2:
                thongKeSanPhamTheoKhoangGiaBan();
                break;

            case 0:
                break;

            default:
                System.out.println("Lua chon khong hop le!");
        }
    }

    // Thong ke ton kho theo loai
    public void thongKeTonKhoTheoLoaiSanPham() {
        int soDoAn = 0;
        int soDoUong = 0;

        int tonDoAn = 0;
        int tonDoUong = 0;

        double vonDoAn = 0;
        double vonDoUong = 0;

        for (int i = 0; i < soLuong; i++) {
            double von = danhSach[i].getDonGia()
                    * danhSach[i].getSoLuongTon();

            if (danhSach[i] instanceof DoAn) {
                soDoAn++;
                tonDoAn += danhSach[i].getSoLuongTon();
                vonDoAn += von;

            } else if (danhSach[i] instanceof DoUong) {
                soDoUong++;
                tonDoUong += danhSach[i].getSoLuongTon();
                vonDoUong += von;
            }
        }

        System.out.println("Loai | So san pham | Tong ton | Gia tri von");
        System.out.println("---------------------------------------------");

        System.out.println("Do an | " + soDoAn + " | "
                + tonDoAn + " | " + (long) vonDoAn);

        System.out.println("Do uong | " + soDoUong + " | "
                + tonDoUong + " | " + (long) vonDoUong);

        System.out.println("TONG | " + soLuong + " | "
                + (tonDoAn + tonDoUong) + " | "
                + (long) (vonDoAn + vonDoUong));
    }

    // Thong ke san pham theo khoang gia ban
    public void thongKeSanPhamTheoKhoangGiaBan() {
        System.out.print("Gia ban tu (VND): ");
        double min = sc.nextDouble();
        sc.nextLine();

        System.out.print("Gia ban den (VND): ");
        double max = sc.nextDouble();
        sc.nextLine();

        if (min > max) {
            System.out.println("Khoang gia khong hop le!");
            return;
        }

        System.out.println("SAN PHAM CO GIA BAN TU "
                + (long) min + " DEN " + (long) max + " VND");

        int dem = 0;
        int tongTon = 0;
        double giaTriTheoGiaBan = 0;

        for (int i = 0; i < soLuong; i++) {
            double gia = danhSach[i].tinhGiaBan();

            if (gia >= min && gia <= max) {
                danhSach[i].xuat();

                dem++;
                tongTon += danhSach[i].getSoLuongTon();
                giaTriTheoGiaBan += gia
                        * danhSach[i].getSoLuongTon();
            }
        }

        if (dem == 0) {
            System.out.println("Khong co san pham nao trong khoang gia nay.");
            return;
        }

        System.out.println("Tong ket: " + dem
                + " san pham | Tong ton: " + tongTon
                + " | Tong gia tri ton: "
                + (long) giaTriTheoGiaBan + " VND");
    }

    // Ban hang
    public boolean banHang(String ma, int sl) {
        SanPham sp = timTheoMa(ma);

        if (sp == null || sl <= 0
                || sp.getSoLuongTon() < sl) {
            return false;
        }

        sp.setSoLuongTon(sp.getSoLuongTon() - sl);

        return true;
    }

    // Nhap kho
    public boolean nhapKho(String ma, int sl) {
        SanPham sp = timTheoMa(ma);

        if (sp == null || sl <= 0) {
            return false;
        }

        sp.setSoLuongTon(sp.getSoLuongTon() + sl);

        return true;
    }

    // Doc file TXT
    @Override 
    public void docFile(String tenFile) {
        try {
            Scanner fs = new Scanner(new File(tenFile));

            while (fs.hasNextLine()) {
                String dong = fs.nextLine();
                SanPham sp = null;

                if (dong.startsWith("DOAN;")) {
                    sp = new DoAn();

                } else if (dong.startsWith("DOUONG;")) {
                    sp = new DoUong();
                }

                if (sp != null) {
                    sp.fromFileString(dong);
                    them(sp);
                }
            }

            fs.close();

        } catch (Exception e) {
            System.out.println("Khong doc duoc file!");
        }
    }

    // Ghi file TXT
    @Override
    public void ghiFile(String tenFile) {
        try {
            PrintWriter pw = new PrintWriter(tenFile);

            for (int i = 0; i < soLuong; i++) {
                pw.println(danhSach[i].toFileString());
            }

            pw.close();

        } catch (Exception e) {
            System.out.println("Khong ghi duoc file " + tenFile);
        }
    }
}
