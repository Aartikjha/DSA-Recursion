package recursion;

import java.util.ArrayList;
import java.util.Scanner;

public class GetMazePathWithJump {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int m = sc.nextInt();
		ArrayList<String> paths = getMazePaths(1, 1, n, m);
		System.out.println(paths);
	}
public static ArrayList<String> getMazePaths(int sr, int sc, int dr, int dc) {

		if (sr == dr && sc == dc) {      // if source and destination will be same.
	        ArrayList<String> bres = new ArrayList<>();
	        bres.add("");       // Return a list with an empty string to allow path building
	        return bres;
	    }
		// For horizontal i.e, column part
		ArrayList<String> paths = new ArrayList<>();
		for (int ms = 1; ms <= dc - sc ; ms++) {  // for jump part
			ArrayList<String> hpaths = getMazePaths(sr, sc+ms, dr, dc);
			   for (String hpath : hpaths) {
			   paths.add("h" + ms + hpath);
			}
		}
		// For Vertical i.e, row part
		 for (int ms = 1; ms <= dr - sr ; ms++) {
		  ArrayList<String> vpaths = getMazePaths(sr+ms, sc, dr, dc);
			 for (String vpath : vpaths) {
				paths.add("v" + ms + vpath);
				}
		 } 
		 // For diagonal part 
		 for (int ms = 1; ms <= dc - sc && ms <= dr - sr ; ms++) {
		      ArrayList<String> dpaths = getMazePaths(sr+ms, sc+ms, dr, dc);
				 for (String dpath : dpaths) {
					paths.add("d" + ms + dpaths);
					}
		}
		return paths;
    }
}
