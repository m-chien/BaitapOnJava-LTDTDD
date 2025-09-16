package Class;
import java.util.Scanner;

public class PhanSo {
	private int tuSo206;
	private int mauSo206;

	public PhanSo() {
		tuSo206 = 0;
		mauSo206 = 1;
	}
	public PhanSo(int tuSo206, int mauSo206) {
		this.tuSo206 = tuSo206;
		this.mauSo206 = mauSo206;
	}

	public void nhapPS(Scanner sc) {
		int a;
		int b;

		do {
			System.out.print("Nhap vao tu so: ");
			a = sc.nextInt();

			System.out.print("Nhap vao mau so: ");
			b = sc.nextInt();

			// kiem tra
			if (b == 0) {
				System.out.println("Mau so khong duoc bang 0. Hay nhap lai!");
			} else {
				tuSo206 = a;
				mauSo206 = b;
			}
		} while (b == 0);
	}

	public void hienThiPS() {
		if (tuSo206 * mauSo206 < 0) {
			System.out.println("\t-" + Math.abs(tuSo206) + "/" + Math.abs(mauSo206));
		} else {
			System.out.println("\t" + Math.abs(tuSo206) + "/" + Math.abs(mauSo206));
		}
	}

	public PhanSo congPS(PhanSo ps2) {
		int a = tuSo206 * ps2.mauSo206 + ps2.tuSo206 * mauSo206;
		int b = mauSo206 * ps2.mauSo206;
		return new PhanSo(a, b);
	}

	public PhanSo truPS(PhanSo ps2) {
		int a = tuSo206 * ps2.mauSo206 - ps2.tuSo206 * mauSo206;
		int b = mauSo206 * ps2.mauSo206;

		return new PhanSo(a, b);
	}

	public PhanSo nhanPS(PhanSo ps2) {
		int a = tuSo206 * ps2.tuSo206;
		int b = mauSo206 * ps2.mauSo206;

		return new PhanSo(a, b);
	}

	public PhanSo chiaPS(PhanSo ps2) {
		int a = tuSo206 * ps2.mauSo206;
		int b = mauSo206 * ps2.tuSo206;

		return new PhanSo(a, b);
	}

	private int timUSCLN(int a, int b) {
		int r = a % b;

		while (r != 0) {
			a = b;
			b = r;
			r = a % b;
		}
		return b;
	}

	public boolean kiemTraToiGian() {
		if (timUSCLN(tuSo206, mauSo206) == 1) {
			return true;
		}
		return false;
	}

	public void toiGianPS() {
		int x = timUSCLN(tuSo206, mauSo206);
		tuSo206 /= x;
		mauSo206 /= x;
	}
}
