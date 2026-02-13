package recursion;

import java.util.Scanner;

public class FloodFill {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int m = sc.nextInt();
		int n = sc.nextInt();
		int[][] arr = new int[m][n];
		for (int i = 0; i < m; i++) {
			for(int j = 0; j < n; j++) {
				arr[i][j] = sc.nextInt();
			}
		}
		boolean[][] visited = new boolean[m][n];
		floodFill(arr, 0, 0, "", visited);

	}
	public static void floodFill(int[][] maze, int row, int col, String path, boolean[][] visited) {
		  // invalid cell
		if (row < 0 || col < 0 || row == maze.length|| col == maze[0].length || maze[row][col] == 1|| visited[row][col] == true) {
			return;
		}
		  // destination reached
		if (row == maze.length-1 && col == maze[0].length-1) {
			System.out.println(path);
			return;
		}
		 // mark visited
		visited[row][col] = true;
		floodFill(maze, row - 1, col, path + "top" , visited);
		floodFill(maze, row, col - 1, path + "left" , visited);
		floodFill(maze, row + 1, col, path + "down" , visited);
		floodFill(maze, row, col + 1, path + "right" , visited);
		visited[row][col] = false; // backtrack
	}

}
