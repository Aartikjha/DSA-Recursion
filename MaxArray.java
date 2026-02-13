//Question: Find Maximum Element in an Array Using Recursion.
// Sample Input : 5 3 7 2 9 5
// Output : 9


package recursion;
import java.util.*;
public class MaxArray {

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
		int max = maxOfArray(arr, 0);
		System.out.println(max);
	}
	public static int maxOfArray(int[] arr,int index) {
		if (index == arr.length -1) {
			return arr[index];
		}
		int maxInSmallArr = maxOfArray(arr, index + 1);
	    if (maxInSmallArr > arr[index]) {
	    	return maxInSmallArr;
	    } else {
	    	return arr[index];
	    }
	}

}

//Approach :
//	
//Faith: I assume that maxOfArray(arr, index + 1) correctly returns the maximum element from the remaining 
//array.

//Expectation: I compare the current element with the maximum returned by the recursive call 
//and return the greater value.
//Base Case: When the index reaches the last element, that element itself is the maximum.
