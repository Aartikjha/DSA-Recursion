package recursion;

import java.util.Scanner;

public class displayArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number of element");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter elements in Array");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		displayArr(arr, 0);
	
	}
	public static void displayArr(int[] arr, int index) {
		if (index == arr.length)
			return;
		
		System.out.println(arr[index]);
		displayArr(arr, index + 1);
	}

}
