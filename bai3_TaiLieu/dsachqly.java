package qlysach;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class dsachqly {
    private ArrayList<tailieu> dsachtailieu206;

    public dsachqly() {
        this.dsachtailieu206 = new ArrayList<tailieu>();
    }

    public dsachqly(ArrayList<tailieu> dsachtailieu206) {
        this.dsachtailieu206 = dsachtailieu206;
    }
    public void themtailieu(tailieu tl)
    {
        dsachtailieu206.add(tl);
    }

    public void nhapdanhsach()
    {
        Scanner sc = new Scanner(System.in);
        tailieu tl;
        System.out.println("nhap so luong tai lieu: ");
        int n = sc.nextInt();sc.nextLine();
        for (int i = 0; i < n; i++)
        {
            int chon=0;
            System.out.println("-------------------MENU----------------");
            System.out.println("1. sach\n2. bao\n3. tap chi");
            System.out.print("vui long chon: ");
            chon = sc.nextInt();
            switch (chon) {
                case 1:
                    tl = new sach();break;
                case 2:
                    tl = new bao();break;
                case 3:
                    tl = new tapchi();break;
                default:
                    tl = new tailieu();break;
            }
            tl.nhapthongtin();
            themtailieu(tl);
        }
    }
    public void hienthithongtin(){
        for (tailieu tl : dsachtailieu206)
        {
            tl.hienthithongtin();
        }
    }
    public void kiemtra(String matl, String theloai)
    {
        for (tailieu tl: dsachtailieu206)
        {
            if(matl.equals(tl.getMatl()) && theloai.equals("sach") && (tl instanceof sach))
            {
                tl.hienthithongtin();
            } else if (matl.equals(tl.getMatl()) && theloai.equals("tap chi") && (tl instanceof tapchi)) {
                tl.hienthithongtin();
            } else if (matl.equals(tl.getMatl()) && theloai.equals("bao") && (tl instanceof bao)) {
                tl.hienthithongtin();
            }
        }
    }

}
