import java.util.Scanner;

public class KhachHang {
	protected String tenChuHo206;
	protected int soNha206;
	protected String maCongTo206;

	public KhachHang() {

	}

	public KhachHang(String tenChuHo206, int soNha206, String maCongTo206) {
		this.tenChuHo206 = tenChuHo206;
		this.soNha206 = soNha206;
		this.maCongTo206 = maCongTo206;
	}

	public void nhapThongTin(Scanner sc) {
		System.out.print("Nhap ten chu ho: ");
		tenChuHo206 = sc.nextLine();
		System.out.print("Nhap so nha: ");
		soNha206 = sc.nextInt();
		sc.nextLine();
		System.out.print("Nhap ma cong to: ");
		maCongTo206 = sc.nextLine();
	}

	public void hienThiThongTin() {
		System.out.println("Ten chu ho: " + tenChuHo206);
		System.out.println("So nha: " + soNha206);
		System.out.println("Ma cong to: " + maCongTo206);
	}
}
