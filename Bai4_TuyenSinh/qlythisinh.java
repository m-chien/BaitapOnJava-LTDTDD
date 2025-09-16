package TuyenSinh;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class qlythisinh {
    ArrayList<thisinh> dsachqly206;

    public qlythisinh() {
        dsachqly206 = new ArrayList<thisinh>();
    }

    public qlythisinh(ArrayList<thisinh> dsachqly206) {
        this.dsachqly206 = dsachqly206;
    }
    public void themthisinh(thisinh ts)
    {
        dsachqly206.add(ts);
    }
    public void nhapdanhsach()
    {
        Scanner sc = new Scanner(System.in);
        thisinh ts;
        int chon,n;
        System.out.println("nhap so luong thi sinh: ");
        n = sc.nextInt();sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.println("thi sinh thuoc khoi nao: ");
            System.out.println("1. Khoi A\n2. Khoi B\n3. Khoi C");
            chon = sc.nextInt();
            sc.nextLine();
            switch (chon) {
                case 1:
                    ts = new khoiA("Toan", "Ly", "Hoa");
                    break;
                case 2:
                    ts = new khoiB("Toan", "Hoa", "Sinh");
                    break;
                case 3:
                    ts = new khoiC("Van", "Su", "Dia");
                    break;
                default:
                    ts = new khoiA();
                    break;
            }
            ts.nhapthisinh();
            themthisinh(ts);
        }
    }
    public void hienthidanhsach()
    {
        int n=dsachqly206.size();
        for (int i = 0; i < n; i++) {
            System.out.println("-------------------------");
            dsachqly206.get(i).hienthongtin();
        }
    }
    public void timkiem(int sbd)
    {
        for(thisinh ts : dsachqly206)
        {
            if(sbd == ts.getSbd())
            {
                ts.hienthongtin();
            }
        }
    }
    public void saveobjectfile()
    {
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;

        try {
            fos = new FileOutputStream("tuyensinh.obj");
            oos = new ObjectOutputStream(fos);

            oos.writeObject(dsachqly206);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            if (fos != null) {
                try {
                    fos.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            if (oos != null) {
                try {
                    oos.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
    public void savetextfile()
    {
        FileOutputStream fos = null;
        try {
            fos = new FileOutputStream("tuyensinh.txt");
            for (thisinh thisinh: dsachqly206)
            {
                String line = thisinh.getline();
                byte[] data = line.getBytes("utf8");
                fos.write(data);
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            if (fos!= null) {
                try {
                    fos.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
    public void readobj()
    {
        FileInputStream fis = null;
        ObjectInputStream ois = null;

        try {
            fis = new FileInputStream("tuyensinh.obj");
            ois = new ObjectInputStream(fis);
            ArrayList<thisinh> datalist = (ArrayList<thisinh>) ois.readObject();
            for (thisinh thisinh: datalist)
            {
                dsachqly206.add(thisinh);
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            if (fis!= null) {
                try {
                    fis.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            if (ois!= null) {
                try {
                    ois.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
}
