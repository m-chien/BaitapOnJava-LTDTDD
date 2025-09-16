package qlyCanBo;

import java.util.ArrayList;
import java.util.Scanner;


public class Qlycanbo {
    private ArrayList<canbo> qlycanbo206 = new ArrayList<>();

    public Qlycanbo() {
        this.qlycanbo206 = new ArrayList<canbo>();
    }

    public Qlycanbo(ArrayList<canbo> qlycanbo206) {
        this.qlycanbo206 = qlycanbo206;
    }
    public void themcanbo(canbo cb)
    {
        qlycanbo206.add(cb);
    }
    public void nhapdanhsach()
    {
        Scanner sc = new Scanner(System.in);
        canbo cb;
        int n;
        System.out.println("nhap so luong can bo: ");
        n = sc.nextInt();sc.nextLine();
        System.out.println("nhap thong tin chi tiet");
        for(int i =0; i<n;i++)
        {
            int chon=0;
            System.out.println("vui long chon"+"(lan nhap thu "+(i+1)+"):");
            System.out.println("1. ky su\n2. nhan vien\n3. cong nhan");
            chon = sc.nextInt();sc.nextLine();
            switch (chon)
            {
                case 1:
                    cb= new kysu();
                    break;
                case 2:
                    cb= new nhanvien();
                    break;
                case 3:
                    cb = new congnhan();
                    break;
                default:
                    cb = new canbo();
                    break;
            }
            cb.nhapthongtin();
            themcanbo(cb);
        }

    }
    public void timkiem(String hoten)
    {
        for (canbo cb : qlycanbo206)
        {
            if(hoten.equals(cb.getHoten()))
            {
                cb.hienthithongtin();
            }
        }
    }
    public void incanbo()
    {
        for (canbo cb : qlycanbo206)
        {
            cb.hienthithongtin();
        }
    }
    

}
