package recursion;

import java.util.Scanner;

public class TowerOfHanoi {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int t1d = sc.nextInt();
		int t2d = sc.nextInt();
		int t3d = sc.nextInt();
		towerOfHanoi(n, t1d, t2d, t3d);
	}
	public static void towerOfHanoi(int n, int t1id, int t2id, int t3id) {
		if (n == 0) {
			return;
		}
		towerOfHanoi(n-1, t1id, t3id, t2id);
		System.out.println(n + "[" + t1id + "->" + t2id);
		towerOfHanoi(n-1, t3id, t2id, t1id);
		
	}

}
