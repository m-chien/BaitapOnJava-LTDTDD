package Qlyhodan;

import java.util.Date;
import java.util.Scanner;

public class HoDan extends Nguoi {
	private int soNguoi206;
	private int soNha206;
	private Nguoi[] list206;

	public HoDan() {
		list206 = new Nguoi[10];
	}

	public HoDan(String hoTen, Date ngaySinh, String ngheNghiep, int soNguoi206, int soNha206) {
		super(hoTen, ngaySinh, ngheNghiep);
		this.soNguoi206 = soNguoi206;
		this.soNha206 = soNha206;
	}

	public void nhapThongTin(Scanner sc) {
		System.out.print("Nhap so nguoi: ");
		soNguoi206 = sc.nextInt();
		sc.nextLine();
		System.out.print("Nhap so nha: ");
		soNha206 = sc.nextInt();
		sc.nextLine();
		System.out.println("Nhap thong tin cho tung nguoi trong ho:");
		for (int i = 0; i < soNguoi206; i++) {
			System.out.println("Nguoi thu " + (i + 1) + " la:");
			list206[i] = new Nguoi();
			list206[i].nhapThongTin(sc);
		}
	}

	public void hienThiThongTin() {
		System.out.println("So nguoi: " + soNguoi206);
		System.out.println("So nha: " + soNha206);
		System.out.println("Thong tin cua tung nguoi trong gia dinh:");
		for (int i = 0; i < soNguoi206; i++) {
			System.out.println("Nguoi thu " + (i + 1) + " la:");
			list206[i].hienThiThongTin();
		}
	}

	public Nguoi[] getList() {
		return list206;
	}

	public int getSoNguoi() {
		return soNguoi206;
	}
}
