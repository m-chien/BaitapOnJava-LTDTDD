package qlyCanBo;

import java.util.Scanner;

public class congnhan extends canbo{
    private String bac206;

    public congnhan() {
    }

    public congnhan(String diachi, String ngaysinh, String hoten, String gioitinh, String bac206) {
        super(diachi, ngaysinh, hoten, gioitinh);
        this.bac206 = bac206;
    }
    public void nhapthongtin()
    {
        Scanner sc= new Scanner(System.in);
        super.nhapthongtin();
        System.out.println("nhap bac206 ");
        bac206 = sc.nextLine();
    }
    public void hienthithongtin()
    {
        super.hienthithongtin();
        System.out.println("bac206: "+ bac206);
    }
}
