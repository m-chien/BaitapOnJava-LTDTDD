package qlysach;

import java.util.Scanner;


public class test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int chon206;
        dsachqly dsach = new dsachqly();
        do {
            System.out.println("-------------------MENU----------------");
            System.out.println("0. thoat\n1. nhap tai lieu\n2. in tai lieu\n3. tim kiem");
            System.out.print("vui long chon206: ");
            chon206 = sc.nextInt();sc.nextLine();
            switch (chon206)
            {
                case 1:
                    dsach.nhapdanhsach();break;
                case 2:
                    dsach.hienthithongtin();break;
                case 3:
                    System.out.print("nhap the loai muon tim (sach, tapchi, bao): ");
                    String theloai = sc.nextLine();
                    System.out.print("nhap ma muon tim: ");
                    String id = sc.nextLine();
                    dsach.kiemtra(id,theloai);
            }
        }while (chon206!=0);
    } 
}
