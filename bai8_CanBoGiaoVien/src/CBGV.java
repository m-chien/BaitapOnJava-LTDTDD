import java.util.Scanner;

public class CBGV extends Nguoi {
	private double luongCung206;
	private double thuong206;
	private double phat206;
	private double luongThucLinh206;

	public CBGV() {

	}

	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);

		System.out.print("Nhap luong cung: ");
		luongCung206 = sc.nextDouble();
		sc.nextLine();
		System.out.print("Nhap thuong: ");
		thuong206 = sc.nextDouble();
		sc.nextLine();
		System.out.print("Nhap phat: ");
		phat206 = sc.nextDouble();
		sc.nextLine();

		luongThucLinh206 = luongCung206 + thuong206 - phat206;
	}

	public void hienThiThongTin() {
		super.hienThiThongTin();

		System.out.println("Luong cung: " + luongCung206);
		System.out.println("Thuong: " + thuong206);
		System.out.println("Phat: " + phat206);
		System.out.println("Luong thuc linh: " + luongThucLinh206);
	}

	public double getLuongThucLinh() {
		return luongThucLinh206;
	}
}
