import java.util.Scanner;

public class Main {

	public static void input(int n, int[][] a, Scanner sc) {
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				System.out.print("\na[" + i + "][" + j + "] = ");
				a[i][j] = sc.nextInt();
			}
		}
	}

	public static void output(int n, int[][] a) {
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				System.out.print(a[i][j] + " ");
			}
			System.out.println();
		}
	}

	public static int tongdc(int n, int[][] a) {
		int sum = 0;
		int i = 0;
		while (i < n) {
			sum += a[i][i];
			i++;
		}
		return sum;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n;

		System.out.print("Nhap kich thuoc cua ma tran: ");
		n = sc.nextInt();
		int[][] a = new int[n][n];
		input(n, a, sc);

		System.out.println("\nMa tran moi nhap: ");
		output(n, a);

		System.out.print("Tong gia tri duong cheo ma tran la: " + tongdc(n, a));
	}
}
