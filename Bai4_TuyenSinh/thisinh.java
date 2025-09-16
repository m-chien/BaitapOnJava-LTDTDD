package TuyenSinh;

import java.io.Serializable;
import java.util.Scanner;

public class thisinh implements Serializable {
    private int sbd206;
    private String hoten206;
    private String diachi206;
    private String dienuutien206;

    public thisinh() {
    }

    public thisinh(int sbd206, String dienuutien206, String diachi206, String hoten206) {
        this.sbd206 = sbd206;
        this.dienuutien206 = dienuutien206;
        this.diachi206 = diachi206;
        this.hoten206 = hoten206;
    }

    public int getSbd() {
        return sbd206;
    }
    public String getline()
    {
        return "so bao danh: "+sbd206 +"\nten: "+hoten206+"\ndia chi: "+diachi206+"\ndien uu tien: "+dienuutien206+"\n";
    }
    public void nhapthisinh()
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so bao danh: ");
        sbd206 = sc.nextInt();
        System.out.print("Nhap ten: ");
        hoten206 = sc.nextLine();sc.nextLine();
        System.out.print("Nhap dia chi: ");
        diachi206 = sc .nextLine();
        System.out.print("nhap dien uu tien: ");
        dienuutien206 = sc.nextLine();
    }
    public void hienthongtin()
    {
        System.out.println("so bao danh: "+sbd206);
        System.out.println("ten: "+hoten206);
        System.out.println("dia chi: "+diachi206);
        System.out.println("dien uu tien: "+dienuutien206);
    }
}
