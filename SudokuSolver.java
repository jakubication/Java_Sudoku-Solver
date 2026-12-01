public class SudokuSolver
{
	public static void main(String[] args)
	{
		int[][] board = {{0,8,2,0,0,4,0,9,0},
						 {5,0,3,0,6,0,0,0,0},
						 {0,9,0,3,0,2,6,0,0},
						 {0,7,5,0,0,3,0,0,0},
						 {3,1,0,0,2,0,0,7,9},
						 {0,0,0,9,0,0,4,1,0},
						 {0,0,7,8,0,5,0,2,0},
						 {0,0,0,0,3,0,9,0,7},
						 {0,6,0,7,0,0,8,3,0}
						};

		solve(board);
		printSudoku(board);
	}

	public static void printSudoku(int[][] board)
	{
		String DASH = "-";
		System.out.println(DASH.repeat(21));

		for(int i = 0; i < board.length; i++)
		{
			if(i % 3 == 0 && i != 0)
			{
				System.out.println(DASH.repeat(21));
			}

			String row_str = "";

			for(int j = 0; j < board[0].length; j++)
			{
				if(j % 3 == 0 && j != 0)
				{
					row_str += "| ";
				}

				row_str += board[i][j] + " ";
			}

			System.out.println(row_str);
		}

		System.out.println(DASH.repeat(21));
	}

	public static int[] findEmpty(int[][] board)
	{
		for(int i = 0; i < board.length; i++)
		{
			for(int j = 0; j < board[0].length; j++)
			{
				if(board[i][j] == 0)
				{
					return new int[] {i,j};
				}
			}
		}

		return null;
	}

	public static boolean isValid(int[][] board, int row, int col, int num)
	{
		//Invalid if num already in row
		for(int col_index = 0; col_index < 9; col_index++)
		{
			if(board[row][col_index] == num)
			{
				return false;
			}
		}

		//Invalid if num already in col
		for(int row_index = 0; row_index < 9; row_index++)
		{
			if(board[row_index][col] == num)
			{
				return false;
			}
		}

		//Invalid if num already in 3x3 Box
		int box_row = (row / 3) * 3;
		int box_col = (col / 3) * 3;

		for(int row_index = box_row; row_index < box_row+3; row_index++)
		{
			for(int col_index = box_col; col_index < box_col+3; col_index++)
			{
				if(board[row_index][col_index] == num)
				{
					return false;
				}
			}
		}

		return true;
	}

	public static boolean solve(int[][] board)
	{
		int[] empty_pos = findEmpty(board);

		if(empty_pos == null)
		{
			return true;
		}

		int row_pos = empty_pos[0];
		int col_pos = empty_pos[1];

		for(int num = 1; num < 10; num++)
		{
			if(isValid(board, row_pos, col_pos, num))
			{
				board[row_pos][col_pos] = num;

				if(solve(board))
				{
					return true;
				}

				board[row_pos][col_pos] = 0;
			}

			
		}

		return false;
	}
}