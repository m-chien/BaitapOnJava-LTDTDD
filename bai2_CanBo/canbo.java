package qlyCanBo;

import java.sql.SQLOutput;
import java.util.Scanner;

public class canbo {
    private String hoten206;
    private String ngaysinh206;
    private String gioitinh206;
    private String diachi206;

    public canbo() {
    }

    public canbo(String diachi206, String ngaysinh206, String hoten206, String gioitinh206) {
        this.diachi206 = diachi206;
        this.ngaysinh206 = ngaysinh206;
        this.hoten206 = hoten206;
        this.gioitinh206 = gioitinh206;
    }

    public void nhapthongtin() {
        Scanner sc = new Scanner(System.in);
        System.out.println("nhap ten: ");
        hoten206 = sc.nextLine();
        System.out.println("nhap ngay sinh: ");
        ngaysinh206 = sc.nextLine();
        System.out.println("nhap gioi tinh: ");
        gioitinh206 = sc.nextLine();
        System.out.println("nhap dia chi: ");
        diachi206 = sc.nextLine();
    }

    public void hienthithongtin() {
        System.out.println("-----------------------------------");
        System.out.println("ho ten: " + hoten206);
        System.out.println("ngay sinh: " + ngaysinh206);
        System.out.println("gioi tinh: " + gioitinh206);
        System.out.println("dia chi: " + diachi206);
    }

    public String getHoten() {
        return hoten206;
    }
}
