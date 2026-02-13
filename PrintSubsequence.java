package recursion;

import java.util.Scanner;

public class PrintSubsequence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String str = sc.next();
		printSubsequence(str, "");

	}
	public static void printSubsequence(String que, String ans) {
		if (que.length() == 0) {
			System.out.println(ans);
			return;
		}
		
		char ch = que.charAt(0);
		String remque = que.substring(1);
		
		printSubsequence(remque, ans + ch);
		printSubsequence(remque, ans + "_");

	}
}
