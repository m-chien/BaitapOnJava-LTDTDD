package qlysach;

import java.util.Scanner;

public class bao extends tailieu {
    private int ngayphathanh206;

    public bao() {
    }

    public bao(String matl, String tenxb, int sobanphathanh, int ngayphathanh206) {
        super(matl, tenxb, sobanphathanh);
        this.ngayphathanh206 = ngayphathanh206;
    }

    public int getNgayphathanh() {
        return ngayphathanh206;
    }

    public void setNgayphathanh(int ngayphathanh206) {
        this.ngayphathanh206 = ngayphathanh206;
    }
    public void nhapthongtin() {
        Scanner sc= new Scanner(System.in);
        super.nhapthongtin();
        System.out.println("nhap ngay phat hanh: ");
        ngayphathanh206 = sc.nextInt();
    }

    public void hienthithongtin() {
        super.hienthithongtin();
        System.out.println("ngay phat hanh: "+ ngayphathanh206);
    }
}
