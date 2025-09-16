import java.util.Scanner;

public class SinhVien {

	protected String hoTen206;
	protected String maSV206;
	protected String ngaySinh206;
	protected String lop206;

	public SinhVien() {

	}

	public SinhVien(String hoTen206, String maSV206, String ngaySinh206, String lop206) {
		this.hoTen206 = hoTen206;
		this.maSV206 = maSV206;
		this.ngaySinh206 = ngaySinh206;
		this.lop206 = lop206;
	}

	public void nhapThongTin(Scanner sc) {
		System.out.print("Nhap ho ten: ");
		hoTen206 = sc.nextLine();

		System.out.print("Nhap ma sinh vien: ");
		maSV206 = sc.nextLine();

		System.out.print("Nhap ngay sinh: ");
		ngaySinh206 = sc.nextLine();

		System.out.print("Nhap lop: ");
		lop206 = sc.nextLine();
	}

	public void hienThiThongTin() {
		System.out.println("Ho ten: " + hoTen206);
		System.out.println("Ngay sinh: " + ngaySinh206);
		System.out.println("Ma sinh vien: " + maSV206);
		System.out.println("Lop: " + lop206);
	}
}
