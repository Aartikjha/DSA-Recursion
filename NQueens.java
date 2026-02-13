package recursion;

import java.util.Scanner;

public class NQueens {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[][] chess = new int[n][n];
		printNQueens(chess, "", 0);

	}
	public static void printNQueens(int[][] chess, String queSoFar, int row ){
		if (row == chess.length) {
			System.out.println(queSoFar);
			return;
		}
		for (int col = 0; col < chess.length; col++) {
			  // Checking if placing queen at (row, col) is safe
			if (isSafeForQueen(chess, row, col)== true) {
				
			chess[row][col] = 1;  // Place the queen
			printNQueens(chess, queSoFar + row + "-" + col + "," , row + 1);
			

            // Backtracking step:
            // Remove the queen and try next column
            chess[row][col] = 0;
			}
		}
	}
		public static boolean isSafeForQueen(int[][] chess,int row, int col) {
			  // Check vertically upward (same column)
			for (int i = row -1, j = col; i >= 0; i--) {
				if (chess[i][j] == 1) {
					return false;
				}
			}

	        // Check left diagonal upward
			for (int i = row -1, j = col- 1; i >= 0 && j >= 0; i--, j--) {
				if (chess[i][j] == 1) {
					return false;
				}
			}
			 // Check right diagonal upward
			for (int i = row -1, j = col + 1; i >= 0 && j < chess.length; i--, j++) {
				if (chess[i][j] == 1) {
					return false;
				}
			}
			
		return true;
	}

}
