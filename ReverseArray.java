package recursion;
import java.util.*;
public class ReverseArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of element");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter elements in array");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		reverseArray(arr, 03);
	}
	public static void reverseArray(int[] arr, int index) {
		if (index == arr.length) {
			return ;
		}
		reverseArray(arr, index + 1);
		System.out.println(arr[index]);
		
	}

}
