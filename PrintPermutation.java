package recursion;

import java.util.Scanner;

public class PrintPermutation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String str = sc.next();
		printPermutation(str, "");

	}
	public static void printPermutation(String que, String ans) {
		
		if (que.length() == 0) {
			System.out.println(ans);
			return;
		}
		
		for (int i = 0; i < que.length(); i++) {
			char ch = que.charAt(i);       // can start from any character
			String remleft = que.substring(0, i);     // left part of remaining character
			String remright = que.substring(i+1);     //  right part of remaining character
			String roq = remleft + remright;          //  concatenated both part
			printPermutation(roq, ans + ch);          //  Recursive call 
			
		}
	}

}
