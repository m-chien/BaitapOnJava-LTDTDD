import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Nguoi {
	protected String hoTen206;
	protected Date ngaySinh206;
	protected String queQuan206;

	public Nguoi() {

	}

	public Nguoi(String hoTen206, Date ngaySinh206, String queQuan206) {
		this.hoTen206 = hoTen206;
		this.ngaySinh206 = ngaySinh206;
		this.queQuan206 = queQuan206;
	}

	public void nhapThongTin(Scanner sc) {
		sc.nextLine();
		System.out.print("Nhap ho ten: ");
		hoTen206 = sc.nextLine();

		System.out.print("Nhap ngay sinh: ");
		String strDate = sc.nextLine();
		ngaySinh206 = strToDate(strDate);

		System.out.print("Nhap que quan: ");
		queQuan206 = sc.nextLine();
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
		System.out.println("Ngay sinh: " + ngaySinh206);
		System.out.println("Que quan: " + queQuan206);
	}

	public String getQueQuan() {
		return queQuan206;
	}

	public Date getNgaySinh() {
		return ngaySinh206;
	}
}
