package recursion;

import java.util.Scanner;

public class PrintKeypadCombination {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String str = sc.next();
		getKeypadCombination(str, "");
	}
	static String[] codes = {"", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tu", "vwx", "yz"};
	
	public static void getKeypadCombination(String que, String ans) {
		if (que.length() == 0) {
			System.out.println(ans);
			return;
		}
		char ch = que.charAt(0);
		String remainQue = que.substring(1);
		
		String codeForch = codes[ch - '0'];
		for (int i = 0; i < codeForch.length(); i++) {
			char ch1 = codeForch.charAt(i);
			getKeypadCombination(remainQue, ans + ch1);
		}
		
	}

}
