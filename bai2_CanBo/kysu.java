package qlyCanBo;

import java.util.Scanner;

public class kysu extends canbo{
    private String nghanhdaotao206;

    public kysu() {
    }

    public kysu(String diachi, String ngaysinh, String hoten, String gioitinh, String nghanhdaotao206) {
        super(diachi, ngaysinh, hoten, gioitinh);
        this.nghanhdaotao206 = nghanhdaotao206;
    }
    public void nhapthongtin()
    {
        Scanner sc = new Scanner(System.in);
        super.nhapthongtin();
        System.out.println("nhap nghanh dao tao ");
        nghanhdaotao206 = sc.nextLine();
    }
    public void hienthithongtin()
    {
        super.hienthithongtin();
        System.out.println("nghanh dao tao: "+ nghanhdaotao206);
    }
}
