package DO_AN_OOP.src.model;

import java.util.Scanner;

public abstract class SanPham {
    Scanner sc = new Scanner(System.in);

    private String maSP;
    private String tenSP;
    private int soLuongTon;
    private double donGia;
    private String donViTinh;

    public SanPham() {
        this.maSP = "";
        this.tenSP = "";
        this.soLuongTon = 0;
        this.donGia = 0;
        this.donViTinh = "";
    }

    // Constructor sao chep
    public SanPham(SanPham a) {
        this.maSP = a.maSP;
        this.tenSP = a.tenSP;
        this.soLuongTon = a.soLuongTon;
        this.donGia = a.donGia;
        this.donViTinh = a.donViTinh;
    }

    // Ham truu tuong: moi loai san pham tu tinh gia ban
    public abstract double tinhGiaBan();

    // Cac thuoc tinh rieng cua tung loai san pham
    public abstract String[] tenThuocTinhRieng();

    public abstract void suaThuocTinhRieng(int viTri);

    // Ghi du lieu vao file
    public abstract String toFileString();

    // Doc du lieu tu file
    public abstract void fromFileString(String dong);

    // Doc cac thuoc tinh chung
    protected void docPhanChung(String[] p) {
        maSP = p[1];
        tenSP = p[2];
        soLuongTon = Integer.parseInt(p[3]);
        donGia = Double.parseDouble(p[4]);
        donViTinh = p[5];
    }

    // Chuyen cac thuoc tinh chung thanh chuoi
    protected String thuocTinhChung() {
        return maSP + ";" + tenSP + ";" + soLuongTon
                + ";" + donGia + ";" + donViTinh;
    }

    // Getter
    public String getMaSP() {
        return this.maSP;
    }

    public String getTenSP() {
        return this.tenSP;
    }

    public int getSoLuongTon() {
        return this.soLuongTon;
    }

    public double getDonGia() {
        return this.donGia;
    }

    public String getDonViTinh() {
        return this.donViTinh;
    }

    // Setter
    public void setMaSP(String a) {
        this.maSP = a;
    }

    public void setTenSP(String a) {
        this.tenSP = a;
    }

    public void setSoLuongTon(int a) {
        this.soLuongTon = a;
    }

    public void setDonGia(double a) {
        this.donGia = a;
    }

    public void setDonViTinh(String a) {
        this.donViTinh = a;
    }

    // Nhap thong tin san pham
    public void nhap() {
        System.out.print("Ma san pham: ");
        maSP = sc.nextLine();

        System.out.print("Ten mon an: ");
        tenSP = sc.nextLine();

        soLuongTon = -1;
        while (soLuongTon < 0) {
            System.out.print("So luong ton (>= 0): ");
            soLuongTon = sc.nextInt();
            sc.nextLine();
        }

        donGia = -1;
        while (donGia < 0) {
            System.out.print("Don gia (>= 0): ");
            donGia = sc.nextDouble();
            sc.nextLine();
        }

        System.out.print("Don vi tinh (phan/cai/ly): ");
        donViTinh = sc.nextLine();
    }

    // Xuat thong tin san pham
    public void xuat() {
        System.out.print(
            maSP + " | " + tenSP
            + " | SL: " + soLuongTon
            + " | Gia: " + donGia
            + " | DVT: " + donViTinh
        );
    }    
}
