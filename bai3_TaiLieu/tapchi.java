package qlysach;

import java.util.Scanner;

public class tapchi extends tailieu {
    private int sophathanh206;
    private int thangphathanh206;

    public tapchi() {
    }

    public tapchi(String matl, String tenxb, int sobanphathanh, int sophathanh206, int thangphathanh206) {
        super(matl, tenxb, sobanphathanh);
        this.sophathanh206 = sophathanh206;
        this.thangphathanh206 = thangphathanh206;
    }

    public int getSophathanh() {
        return sophathanh206;
    }

    public void setSophathanh(int sophathanh206) {
        this.sophathanh206 = sophathanh206;
    }

    public int getThangphathanh() {
        return thangphathanh206;
    }

    public void setThangphathanh(int thangphathanh206) {
        this.thangphathanh206 = thangphathanh206;
    }

    public void nhapthongtin() {
        super.nhapthongtin();
        System.out.println("nhap so phat hanh: ");
        sophathanh206 = sc.nextInt();
        System.out.println("nhap thang phat hanh: ");
        thangphathanh206 = sc.nextInt();
    }

    public void hienthithongtin() {
        super.hienthithongtin();
        System.out.println("so phat hanh: "+ sophathanh206);
        System.out.println("thang phat hanh: "+ thangphathanh206);
    }
}
