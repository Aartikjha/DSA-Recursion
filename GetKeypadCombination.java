//Question: Keypad Combinations Using Recursion
//
//Write a Java program to generate all possible letter combinations for a given numeric string based on a mobile
//keypad mapping.
//Each digit maps to a set of characters as shown below:
//	0 → ""
//	1 → "abc"
//	2 → "def"
//	3 → "ghi"
//	4 → "jkl"
//	5 → "mno"
//	6 → "pqrs"
//	7 → "tu"
//	8 → "vwx"
//	9 → "yz"
// input :  678
// Output : [ptv, ptw, ptx, puv, puw, pux, qtv, qtw, qtx, quv, quw, qux, rtv, rtw, rtx, ruv, ruw, rux, stv, stw, stx, suv, suw, sux]
// Total combination : 4 × 2 × 3 = 24 



package recursion;
import java.util.*;
public class GetKeypadCombination {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.next();
		ArrayList<String> words = gkc(str);
		System.out.println(words);
	}
	static String[] codes = {"", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tu", "vwx","yz"};
	public static ArrayList<String> gkc(String str) {
    	// base case
        if (str.length() == 0) {
            ArrayList<String> bres = new ArrayList<>();
            bres.add("");
            return bres;
        }
        // 678
        char ch = str.charAt(0);  // 6
        String sub = str.substring(1);  // 78
        
        ArrayList<String> reRes = gkc(sub);   // 6 words of 78 , considered that we will get as assumption
        ArrayList<String> myres = new ArrayList<>();   // Need to make 24 words of 678
        
        String codeCh = codes[ch - '0'];
        for (int i = 0; i < codeCh.length(); i++) {
        	char ch1 = codeCh.charAt(i);
            for (String rstr : reRes){
            myres.add(ch1 + rstr);
       }
	}
       return myres;
	}
}
//
//Faith:
//I believe that my recursive function gkc(sub) will correctly
//return all possible keypad combinations for the remaining substring sub.
//Expectation:
//Using the result of gkc(sub), I need to generate all combinations that start with the current
//digit’s characters.
//Explanation:
//
//Outer loop → picks one character from "pqrs"
//
//Inner loop → attaches it to every combination of "78"
//
//This forms cross product
//Base Case: When the input string is empty, I return a list containing an empty string.

// Final Recursion Flow
//gkc("678")
//→ gkc("78")   // faith
//→ gkc("8")
//→ gkc("")     // base case
//
//Then combinations are built while returning

