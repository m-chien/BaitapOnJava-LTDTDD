package qlyCanBo;

import java.util.Scanner;

public class nhanvien extends canbo{
    private String congviec206;

    public nhanvien() {
    }

    public nhanvien(String diachi, String ngaysinh, String hoten, String gioitinh, String congviec206) {
        super(diachi, ngaysinh, hoten, gioitinh);
        this.congviec206 = congviec206;
    }
    public void nhapthongtin()
    {
        Scanner sc= new Scanner(System.in);
        super.nhapthongtin();
        System.out.println("nhap cong viec: ");
        congviec206 = sc.nextLine();
    }
    public void hienthithongtin()
    {
        super.hienthithongtin();
        System.out.println("cong viec: "+ congviec206);
    }
}
