package qlyCanBo;

import java.awt.desktop.SystemSleepEvent;
import java.util.Scanner;

public class test {
     public static void main (String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Qlycanbo qlcb = new Qlycanbo();
        int chon;
        do{

            System.out.println("\n-----------------MENU-------------------");
            System.out.println("0. thoat\n1. nhap can bo\n2. in can bo\n3. tim kiem can bo");
            System.out.print("chon: ");
            chon=sc.nextInt();
            switch (chon)
            {
                case 1:
                    qlcb.nhapdanhsach();
                    break;
                case 2:
                    qlcb.incanbo();
                    break;
                case 3:
                    System.out.print("nhap ten can tim kiem: ");
                    sc.nextLine();
                    String name = sc.nextLine();
                    qlcb.timkiem(name);
                    break;
            }

            }while (chon!=0);
    }
}
