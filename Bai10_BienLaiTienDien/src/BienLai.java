import java.util.Scanner;

public class BienLai extends KhachHang {
	private int chiSoMoi206;
	private int chiSoCu206;
	private double tien206;

	public BienLai() {

	}

	public BienLai(int chiSoMoi206, int chiSoCu206, double tien206) {
		this.chiSoMoi206 = chiSoMoi206;
		this.chiSoCu206 = chiSoCu206;
		this.tien206 = tien206;
	}

	public BienLai(String tenChuHo, int chiSoMoi206, int chiSoCu206, double tien206) {
		this.tenChuHo206 = tenChuHo;
		this.chiSoMoi206 = chiSoMoi206;
		this.chiSoCu206 = chiSoCu206;
		this.tien206 = tien206;
	}

	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);
		System.out.print("Nhap chi so moi: ");
		chiSoMoi206 = sc.nextInt();
		sc.nextLine();
		System.out.print("Nhap chi so cu: ");
		chiSoCu206 = sc.nextInt();
		sc.nextLine();
		tien206 = (chiSoMoi206 - chiSoCu206) * 750;
	}

	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("Chi so moi: " + chiSoMoi206);
		System.out.println("Chi so cu: " + chiSoCu206);
		System.out.println("Tien: : " + tien206);
	}
}
