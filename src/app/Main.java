
package DO_AN_OOP.src.app;

import java.util.Scanner;
import DO_AN_OOP.src.quanly.QLDA;
import DO_AN_OOP.src.quanly.QLDSSP;
import DO_AN_OOP.src.quanly.QLDSKH;
import DO_AN_OOP.src.quanly.QLDSNV;
import DO_AN_OOP.src.quanly.QLDSNCC;
import DO_AN_OOP.src.quanly.QLDSHD;
import DO_AN_OOP.src.quanly.QLDSPNH;
import DO_AN_OOP.src.quanly.QLDSCTHD;
import DO_AN_OOP.src.quanly.QLDSCTPNH;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Nap du lieu tu cac file txt cua folder model
        QLDA.docTatCa();

        int chon;
        do {
            System.out.println("\n===== QUAN LY CUA HANG DO AN NHANH =====");
            System.out.println("1. Quan ly san pham");
            System.out.println("2. Quan ly khach hang");
            System.out.println("3. Quan ly nhan vien");
            System.out.println("4. Quan ly nha cung cap");
            System.out.println("5. Quan ly hoa don");
            System.out.println("6. Quan ly phieu nhap hang");
            System.out.println("7. Quan ly chi tiet hoa don");
            System.out.println("8. Quan ly chi tiet phieu nhap");
            System.out.println("9. Luu du lieu ra file");
            System.out.println("0. Thoat (tu dong luu)");
            System.out.print("Chon: ");

            try {
                chon = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so tu 0 den 9!");
                chon = -1;
                continue;
            }

            switch (chon) {
                case 1:
                    QLDSSP.menu();
                    break;
                case 2:
                    QLDSKH.menu();
                    break;
                case 3:
                    QLDSNV.menu();
                    break;
                case 4:
                    QLDSNCC.menu();
                    break;
                case 5:
                    QLDSHD.menu();
                    break;
                case 6:
                    QLDSPNH.menu();
                    break;
                case 7:
                    QLDSCTHD.menu();
                    break;
                case 8:
                    QLDSCTPNH.menu();
                    break;
                case 9:
                    QLDA.ghiTatCa();
                    System.out.println("Da luu du lieu ra file!");
                    break;
                case 0:
                    QLDA.ghiTatCa();
                    System.out.println("Da luu du lieu. Tam biet!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);
    }
}