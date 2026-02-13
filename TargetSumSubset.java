//Given an array of integers and a target value, print all subsets of the array whose sum is equal to the given target.
// Input : 10, 20, 30, 40, 50
// Target : 70
// Output : 10 20 40 , 20 50 ,30 40

package recursion;

import java.util.Scanner;

public class TargetSumSubset {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number of element");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter elements");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println("Enter Target");
		int target = sc.nextInt();
		targetSumSubset(arr, 0, "", 0, target);

	}
public static void targetSumSubset(int[] arr, int index, String set, int sumOfSubset, int target) {
	 if (index == arr.length) {
		 if (sumOfSubset == target) {
			 System.out.println(set);
		 }
		 return;
	 }
	
	  targetSumSubset(arr, index + 1,set + arr[index] + " ", sumOfSubset + arr[index], target);
	  targetSumSubset(arr, index + 1,set ,sumOfSubset ,target);
}
}

//Approach :
//Use recursion with backtracking.
//At each index, make two recursive calls:
//Include the current element in the subset.
//Exclude the current element from the subset.

// When the index reaches the end of the array:
//If the subset sum equals the target, print the subset.
