package TuyenSinh;

import java.util.Scanner;

public class test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        qlythisinh qly = new qlythisinh();
        int chon = 0;
        do {
            System.out.println("------------------Menu------------------");
            System.out.println("0. thoat\n1.nhap danh sach thi sinh\n2. hien thi danh sach\n3. tim kiem thi sinh\n4. lưu file dạng text\n5. lưu file dạng obj\n6. đọc file");
            chon = sc.nextInt();
            switch (chon) {
                case 1:
                    qly.nhapdanhsach();
                    break;
                case 2:
                    qly.hienthidanhsach();
                    break;
                case 3:
                    System.out.print("nhap so bao danh: ");
                    int sbd = sc.nextInt();
                    sc.nextLine();
                    qly.timkiem(sbd);
                    break;
                case 4:
                {
                    qly.savetextfile();
                    break;
                }
                case 5:
                {
                    qly.saveobjectfile();
                    break;
                }
                case 6:
                {
                    qly.readobj();
                    break;
                }
            }
        } while (chon != 0);

    }
}
