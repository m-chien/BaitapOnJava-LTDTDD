package Qlyhodan;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Nguoi {
	private String hoTen206;
	private Date ngaySinh206;
	private String ngheNghiep206;

	public Nguoi() {

	}

	public Nguoi(String hoTen206, Date ngaySinh206, String ngheNghiep206) {
		this.hoTen206 = hoTen206;
		this.ngaySinh206 = ngaySinh206;
		this.ngheNghiep206 = ngheNghiep206;
	}

	public void nhapThongTin(Scanner sc) {
		System.out.print("Nhap ho ten: ");
		hoTen206 = sc.nextLine();
		System.out.print("Nhap ngay sinh: ");
		String strDate = sc.nextLine();
		ngaySinh206 = strToDate(strDate);
		System.out.print("Nhap nghe nghiep: ");
		ngheNghiep206 = sc.nextLine();
	}

	private Date strToDate(String strDate) {
		Date date = null;

		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

		try {
			date = sdf.parse(strDate);
		} catch (ParseException e) {
			System.out.println("Loi dinh dang ngay thang!");
		}

		return date;
	}

	public void hienThiThongTin() {
		System.out.println("Ho ten: " + hoTen206);
		System.out.println("Ngay sinh: " + dateToString(ngaySinh206));
		System.out.println("Nghe nghiep: " + ngheNghiep206);
	}

	private String dateToString(Date date) {
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

		String strDate = sdf.format(date);

		return strDate;
	}

	public Date getNgaySinh() {
		return ngaySinh206;
	}
}
