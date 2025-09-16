import java.util.Scanner;

public class HocSinh extends Nguoi {
	private String lop206;
	private String khoHoc206;
	private String kyHoc206;

	public HocSinh() {

	}

	public HocSinh(String hoTen, String lop206, String khoaHoc, String kyHoc206) {
		this.hoTen206 = hoTen;
		this.lop206 = lop206;
		this.khoHoc206 = khoaHoc;
		this.kyHoc206 = kyHoc206;
	}

	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);

		System.out.print("Nhap lop: ");
		lop206 = sc.nextLine();

		System.out.print("Nhap khoa hoc: ");
		khoHoc206 = sc.nextLine();

		System.out.print("Nhap ky hoc: ");
		kyHoc206 = sc.nextLine();
	}

	public void hienThiThongTin() {
		super.hienThiThongTin();

		System.out.println("Lop: " + lop206);
		System.out.println("Khoa hoc: " + khoHoc206);
		System.out.println("Ky hoc: " + kyHoc206);
	}

	public String getLop() {
		return lop206;
	}
}
