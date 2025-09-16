import java.util.Scanner;

public class KhachTro extends Nguoi {
	private int soNgayTro206;
	private String loaiPhong206;
	private double giaPhong206;

	public KhachTro() {

	}

	public KhachTro(String hoTen, int CMND, int soNgayTro206, String loaiPhong206, double giaPhong206) {
		this.hoTen206 = hoTen;
		this.CMND206 = CMND;
		this.soNgayTro206 = soNgayTro206;
		this.loaiPhong206 = loaiPhong206;
		this.giaPhong206 = giaPhong206;
	}

	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);

		System.out.print("Nhap so ngay tro: ");
		soNgayTro206 = sc.nextInt();
		sc.nextLine();
		System.out.print("Nhap loai phong: ");
		loaiPhong206 = sc.nextLine();
		System.out.print("Nhap gia phong: ");
		giaPhong206 = sc.nextDouble();
		sc.nextLine();
	}

	public void hienThiThongTin() {
		super.hienThiThongTin();

		System.out.println("So ngay tro: " + soNgayTro206);
		System.out.println("Loai phong: " + loaiPhong206);
		System.out.println("Gia phong: " + giaPhong206);
	}
	public int getSoNgayTro() {
		return soNgayTro206;
	}

	public double getGiaPhong() {
		return giaPhong206;
	}


}
