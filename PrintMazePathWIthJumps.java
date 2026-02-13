package recursion;

import java.util.Scanner;

public class PrintMazePathWIthJumps {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int m = sc.nextInt();
		int n = sc.nextInt();
		printMazePathWithJumps(1, 1, m, n, "");
	}

	public static void printMazePathWithJumps(int sr, int sc, int dr, int dc, String path) {
		if (sr == dr && sc == dc) {
			System.out.println(path);
			return;
		}
		
		for (int ms = 1; ms <= dc - sc; ms++) {
			printMazePathWithJumps(sr, sc + ms, dr, dc, path + "h" + ms);
		}
		for (int ms = 1; ms <= dr - sr; ms++) {
			printMazePathWithJumps(sr + ms, sc , dr, dc, path + "v" + ms);
		}
		for (int ms = 1; ms <= dc - sc && ms <= dr - sr; ms++) {
			printMazePathWithJumps(sr + ms, sc + ms, dr, dc, path + "d" + ms);
		}
	}
}
