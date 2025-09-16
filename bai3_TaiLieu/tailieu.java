package qlysach;

import java.util.Scanner;

public class tailieu {
    Scanner sc = new Scanner(System.in);
    private String matl206,tenxb206;
    private int sobanphathanh206;
    
    public tailieu() {
    }
    public tailieu(String matl206, String tenxb206, int sobanphathanh206) {
        this.matl206 = matl206;
        this.tenxb206 = tenxb206;
        this.sobanphathanh206 = sobanphathanh206;
    }
    public String getMatl() {
        return matl206;
    }
    public void setMatl(String matl206) {
        this.matl206 = matl206;
    }
    public String getTenxb() {
        return tenxb206;
    }
    public void setTenxb(String tenxb206) {
        this.tenxb206 = tenxb206;
    }
    public int getSobanphathanh() {
        return sobanphathanh206;
    }
    public void setSobanphathanh(int sobanphathanh206) {
        this.sobanphathanh206 = sobanphathanh206;
    }

    public void nhapthongtin()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("nhap ma tai lieu: ");
        matl206 = sc.nextLine();
        System.out.println("nhap ten nha xuat ban: ");
        tenxb206 = sc.nextLine();
        System.out.println("nhap so ban phat hanh: ");
        sobanphathanh206 = sc.nextInt();
    }
    public void hienthithongtin()
    {
        System.out.println("-----------------------------------\n"+"ma tai lieu: "+matl206);
        System.out.println("ten xuat ban: "+ tenxb206);
        System.out.println("so ban phat hanh: "+ sobanphathanh206);
    }
}
