//Problem Statement: Get Stairs Paths (Recursion)
//
//You are given an integer n, representing the number of stairs.
//A person is standing at the bottom and wants to reach the top.
//The person can climb:
//1 stair
//2 stairs
//3 stairs
//at a time.
//Write a recursive function that returns all possible paths the person can take to reach the top 
//of the staircase.

package recursion;

import java.util.ArrayList;
import java.util.Scanner;

public class GetStairsPath {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		ArrayList<String> path = getStairsPaths(n);
		System.out.println(path);
	}
	public static ArrayList<String> getStairsPaths(int n) {
		 if (n == 0) {
	            ArrayList<String> bres = new ArrayList<>();
	            bres.add("");
	            return bres;
	        } else if(n < 0){
	        	ArrayList<String> bres = new ArrayList<>();
	            return bres;
	        }
		ArrayList<String> paths1 = getStairsPaths(n - 1);
		ArrayList<String> paths2 = getStairsPaths(n - 2);
		ArrayList<String> paths3 = getStairsPaths(n - 3);
		
		ArrayList<String> paths = new ArrayList<>();
		
		for (String path: paths1) {
			paths.add(1 + path);
		}
		for (String path: paths2) {
			paths.add(2 + path);
		}
		for (String path: paths3) {
			paths.add(3 + path);
		}
      return paths;
	}
}
//  faith :
//getStairsPaths(n - 1) will correctly return all paths to climb n-1 stairs
//
//getStairsPaths(n - 2) will correctly return all paths to climb n-2 stairs
//
//getStairsPaths(n - 3) will correctly return all paths to climb n-3 stairs
//Linking Faith to Expectation (Self Work)
//
//To climb n stairs:
//
//If I take a 1-step jump, then all valid paths are
//"1" + each path from getStairsPaths(n - 1)
//
//If I take a 2-step jump, then all valid paths are
//"2" + each path from getStairsPaths(n - 2)
//
//If I take a 3-step jump, then all valid paths are
//"3" + each path from getStairsPaths(n - 3)
//
//By combining all these paths, I fulfill my expectation for getStairsPaths(n).
