package qlysach;

import java.util.Scanner;

public class sach extends tailieu {
    Scanner sc = new Scanner(System.in);
    private String tentgia206;
    private int sotrang206;

    public sach() {
    }

    public sach(String matl, String tenxb, int sobanphathanh, int sotrang206, String tentgia206) {
        super(matl, tenxb, sobanphathanh);
        this.sotrang206 = sotrang206;
        this.tentgia206 = tentgia206;
    }

    public void nhapthongtin()
    {
        Scanner sc= new Scanner(System.in);
        super.nhapthongtin();
        System.out.println("nhap ten tac gia: ");
        tentgia206 = sc.nextLine();
        System.out.println("nhap so trang: ");
        sotrang206 = sc.nextInt();
    }

    public void hienthithongtin() {
        super.hienthithongtin();
        System.out.println("ten tac gia: "+ tentgia206);
        System.out.println("so trang: "+ sotrang206);
    }
}
