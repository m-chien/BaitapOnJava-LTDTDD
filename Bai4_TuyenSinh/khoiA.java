package TuyenSinh;

public class khoiA extends thisinh{
    private String mon1206;
    private String mon2206;
    private String mon3206;

    public khoiA() {
    }

    public khoiA(String mon1206, String mon2206, String mon3206) {
        this.mon1206 = mon1206;
        this.mon2206 = mon2206;
        this.mon3206 = mon3206;
    }

    public String getMon1() {
        return mon1206;
    }

    public String getMon2() {
        return mon2206;
    }

    public String getMon3() {
        return mon3206;
    }

    public void nhapthisinh() {
        super.nhapthisinh();
        this.mon1206 = getMon1();
        this.mon2206 = getMon2();
        this.mon3206 = getMon3();
    }
    public void hienthongtin() {
        super.hienthongtin();
        System.out.println("to hop mon: "+mon1206+" "+mon2206+" "+mon3206);
    }
}
