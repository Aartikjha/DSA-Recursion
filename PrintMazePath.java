package recursion;

import java.util.Scanner;

public class PrintMazePath {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int m = sc.nextInt();
		int n = sc.nextInt();
		printMazePath(1, 1, m, n, "");

	}
	public static void printMazePath(int sr, int sc, int dr, int dc, String path) {
		if (sr > dr || sc > dc) {
			return;
		}
		if (sr == dr && sc == dc) {
			System.out.println(path);
			return;
		}
		
		printMazePath(sr, sc + 1, dr, dc, path + "h");
		printMazePath(sr + 1, sc , dr, dc, path + "v");
		
	}

}
