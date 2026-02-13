//Given a string consisting of digits (0–9), where
//1 → a, 2 → b, 3 → c, …, 26 → z.

//Question:
//Print all possible encodings of the given digit string such that:
// Input: 123
// Output : abc ,aw, lc

	
package recursion;

import java.util.Scanner;

public class PrintEncoding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String str = sc.next();
		printEncoding(str, "");

	}
	public static void printEncoding(String que,String ans) {
		if (que.length() == 0) {
			System.out.println(ans);
			return;
		} else if(que.length() == 1) {
			char ch = que.charAt(0);
			if (ch == '0') {
				return;
			} else {
				int chV = ch - '0';
				char c = (char)('a' + chV - 1);
				System.out.println(ans + c);
			}
		} else {
			char ch = que.charAt(0);
			String remQue = que.substring(1);
			
			if (ch == '0') {
				return;
			} else {
				int chV = ch - '0';
				char c = (char)('a' + chV - 1);
				printEncoding(remQue, ans + c);
			}
			      // when it will take 10 to 26 .
			String ch12 = que.substring(0, 2);  
			String roq = que.substring(2);
			
			int ch12v = Integer.parseInt(ch12);  // Converting String to integer  value
			if (ch12v < 26) {
				char c = (char)('a' + ch12v - 1);
				printEncoding(roq, ans + c);
			}
		}
	}

}

//Approach 
//Use recursion to process the string.
//
//Maintain:
//que → remaining string to process
//ans → answer formed so far

//Base Cases:
//If que is empty → print ans
//If first character is '0' → invalid, return

//Recursive Steps:

//Single digit choice
//Take first digit
//Convert it to a character ('a' + digit - 1)--->  'a' + 6 - 1 = 'a' + 5 = f , for removing a count we are ding - here
//Recur for remaining string
//Two digit choice
//Take first two digits
//Convert to integer
//If value is between 10–26
//Convert to character
//Recur for remaining string after two digits
