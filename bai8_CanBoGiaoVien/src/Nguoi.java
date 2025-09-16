import java.util.Scanner;

public class Nguoi {
	protected String hoTen206;
	protected String ngaySinh206;
	protected String queQuan206;

	public Nguoi() {

	}

	public Nguoi(String hoTen206, String ngaySinh206, String queQuan206) {
		this.hoTen206 = hoTen206;
		this.ngaySinh206 = ngaySinh206;
		this.queQuan206 = queQuan206;
	}

	public void nhapThongTin(Scanner sc) {
		System.out.print("Nhap ho ten: ");
		hoTen206 = sc.nextLine();
		System.out.print("Nhap ngay sinh: ");
		ngaySinh206 = sc.nextLine();
		System.out.print("Nhap que quan: ");
		queQuan206 = sc.nextLine();
	}

	public void hienThiThongTin() {
		System.out.println("Ho ten: " + hoTen206);
		System.out.println("Ngay sinh: " + ngaySinh206);
		System.out.println("Que quan: " + queQuan206);
	}
}
