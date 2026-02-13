package recursion;

import java.util.Scanner;

public class CalculatePower {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter x");
		int x = sc.nextInt();
		System.out.println("Enter n2");
		int n = sc.nextInt();
		int xn = power(x, n);
		System.out.println(xn);
	}
	public static int power(int x, int n) {
		if (n == 0) {
			return 1;
		}
		int xnm1 = power(x, n-1);
		int xn = x * xnm1;
		return xn;
	}

}
