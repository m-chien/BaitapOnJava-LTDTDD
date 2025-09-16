import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class TheMuon extends SinhVien {

	private int soMuon206;
	private Date ngayMuon206;
	private Date hanTra206;
	private String soHieu206;
	public TheMuon() {

	}

	public TheMuon(int soMuon206, Date ngayMuon206, String soHieu206) {
		this.soMuon206 = soMuon206;
		this.ngayMuon206 = ngayMuon206;
		this.soHieu206 = soHieu206;
	}

	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);

		System.out.print("Nhap so muon: ");
		soMuon206 = sc.nextInt();
		sc.nextLine();

		System.out.print("Nhap ngay muon: ");
		String strNgayMuon = sc.nextLine();
		ngayMuon206 = strToDate(strNgayMuon);

		String strNgayTra = "31-12-2020";
		hanTra206 = strToDate(strNgayTra);

		System.out.println("Nhap so hieu: ");
		soHieu206 = sc.nextLine();
	}

	private Date strToDate(String strNgayMuon) {
		Date date = null;

		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

		try {
			date = sdf.parse(strNgayMuon);
		} catch (ParseException e) {
			System.out.println("Loi dinh dang ngay thang!");
		}

		return date;
	}

	public void hienThiThongTin() {
		super.hienThiThongTin();

		System.out.println("So phieu muon: " + soMuon206);
		System.out.println("Ngay muon: " + ngayMuon206);
		System.out.println("Han tra: " + hanTra206);
		System.out.println("So hieu: " + soHieu206);
	}

	public Date getHanTra() {
		return hanTra206;
	}
}
