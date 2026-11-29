
package DO_AN_OOP;

import java.util.Scanner;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in, "UTF-8");

        QuanLyKhachHang qlKH = new QuanLyKhachHang(sc);
        QuanLyKhuyenMai qlKM = new QuanLyKhuyenMai(sc);
        QUAN_LY_NHAN_VIEN qlNV = new QUAN_LY_NHAN_VIEN();


        int chon;

        do {
            System.out.println("\n===== QUAN LY CUA HANG DO AN NHANH =====");
            System.out.println("1. Hien thi danh sach khach hang");
            System.out.println("2. Them khach hang");
            System.out.println("3. Hien thi danh sach khuyen mai");
            System.out.println("4. Them khuyen mai");
            System.out.println("5. Xac dinh khach hang khi lap hoa don (thu)");
            System.out.println("6. Quan ly san pham (giao dien)");
            System.out.println("7. Quan ly san pham (console)");
            System.out.println("8. Xuat hoa don va thanh toan");
            System.out.println("9. Quan ly nhan vien");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");

            try {
                chon = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                chon = -1;
            }

            switch (chon) {
                case 1:
                    qlKH.hienThiDanhSach();
                    break;

                case 2:
                    qlKH.themKhachHang();
                    break;

                case 3:
                    qlKM.hienThiDanhSach();
                    break;

                case 4:
                    qlKM.themKhuyenMai();
                    break;

                case 5:
                    qlKH.timKhachDeLapHoaDon();
                    break;

                case 6:
                    SwingUtilities.invokeLater(() ->
                            new ManHinhSanPham().setVisible(true)
                    );
                    break;

                case 7:
                    QuanLySanPham.menu(sc);
                    break;

                case 8:
                    SwingUtilities.invokeLater(() ->
                            new QUAN_LY_HOA_DON().setVisible(true)
                    );
                    break;

                case 9:
                    menuNhanVien(sc, qlNV);
                    break;

                case 0:
                    System.out.println(
                            "Tong khach hang da tao trong phien: "
                                    + KhachHang.getDem()
                    );
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }

        } while (chon != 0);
    }
        private static void menuNhanVien(
                Scanner sc, QUAN_LY_NHAN_VIEN qlNV) {

            String chon;

            do {
                System.out.println("\n===== QUAN LY NHAN VIEN =====");
                System.out.println("1. Hien thi danh sach");
                System.out.println("2. Them nhan vien");
                System.out.println("3. Tim nhan vien");
                System.out.println("4. Sua nhan vien");
                System.out.println("5. Xoa nhan vien");
                System.out.println("0. Quay lai");
                System.out.print("Chon: ");

                chon = sc.nextLine().trim();

                switch (chon) {
                    case "1":
                        qlNV.hienThiDanhSach();
                        break;

                    case "2": {
                        System.out.print("Ma NV: ");
                        String ma = sc.nextLine();

                        System.out.print("Ho ten: ");
                        String ten = sc.nextLine();

                        System.out.print("So dien thoai: ");
                        String sdt = sc.nextLine();

                        System.out.print("Chuc vu: ");
                        String chucVu = sc.nextLine();

                        System.out.print("Luong: ");
                        try {
                            double luong =
                                    Double.parseDouble(sc.nextLine());

                            if (!Double.isFinite(luong) || luong < 0) {
                                System.out.println("Luong khong hop le!");
                                break;
                            }

                            NHAN_VIEN nv = new NHAN_VIEN(
                                    ma, ten, sdt, chucVu, luong, null
                            );

                            if (qlNV.themNhanVien(nv)) {
                                System.out.println("Them thanh cong!");
                            } else {
                                System.out.println("Them that bai!");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Luong phai la so!");
                        }
                        break;
                    }

                    case "3": {
                        System.out.print("Nhap ma NV: ");
                        String ma = sc.nextLine();

                        NHAN_VIEN nv = qlNV.timNhanVien(ma);

                        if (nv != null) {
                            nv.hienThiThongTin();
                        } else {
                            System.out.println("Khong tim thay!");
                        }
                        break;
                    }

                    case "4": {
                        System.out.print("Ma NV can sua: ");
                        String ma = sc.nextLine();

                        if (qlNV.timNhanVien(ma) == null) {
                            System.out.println("Khong tim thay!");
                            break;
                        }

                        System.out.print("Ho ten moi: ");
                        String ten = sc.nextLine();

                        System.out.print("SDT moi: ");
                        String sdt = sc.nextLine();

                        System.out.print("Chuc vu moi: ");
                        String chucVu = sc.nextLine();

                        System.out.print("Luong moi: ");
                        try {
                            double luong =
                                    Double.parseDouble(sc.nextLine());

                            if (!Double.isFinite(luong) || luong < 0) {
                                System.out.println("Luong khong hop le!");
                                break;
                            }

                            boolean ok = qlNV.suaNhanVien(
                                    ma, ten, sdt, chucVu, luong
                            );

                            System.out.println(
                                    ok ? "Sua thanh cong!" : "Sua that bai!"
                            );
                        } catch (NumberFormatException e) {
                            System.out.println("Luong phai la so!");
                        }
                        break;
                    }

                    case "5": {
                        System.out.print("Ma NV can xoa: ");
                        String ma = sc.nextLine();

                        boolean ok = qlNV.xoaNhanVien(ma);

                        System.out.println(
                                ok ? "Xoa thanh cong!" : "Khong tim thay!"
                        );
                        break;
                    }

                    case "0":
                        System.out.println("Quay lai menu chinh.");
                        break;

                    default:
                        System.out.println("Lua chon khong hop le!");
                }

            } while (!chon.equals("0"));
        }

    }

