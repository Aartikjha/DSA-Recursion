package recursion;

import java.util.ArrayList;
import java.util.Scanner;

public class GetMazePaths {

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
	        bres.add("");      // Return a list with an empty string to allow path building
	        return bres;
	    }
		ArrayList<String> hpaths = new ArrayList<>();
		ArrayList<String> vpaths = new ArrayList<>();
		
		if (sc < dc) {
			hpaths = getMazePaths(sr, sc+1, dr, dc);   // based on column
		}
		if (sr < dr) {
		vpaths = getMazePaths(sr+1, sc, dr, dc);   // based on row
		}
		
		ArrayList<String> paths = new ArrayList<>();
		
		for (String hpath : hpaths) {
			paths.add("h" + hpath);
		}
		for (String vpath : vpaths) {
			paths.add("v" + vpath);
		}
		return paths;
	}

}
