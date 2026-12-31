class Solution
{
    public void solveSudoku(char[][] board) 
    {
        sudoku(board);
    }
    public static boolean sudoku(char[][] board)
    {
        int rows = board.length;
        int cols = board[0].length;

        for(int i = 0; i < rows; i++)
        {
            for(int j = 0; j < cols; j++)
            {
                if(board[i][j] == '.')
                {
                    for(char k = '1'; k <= '9'; k++)
                    {
                        if(isPossible(board, i, j, k))
                        {
                            board[i][j] = k;
                            if(sudoku(board))
                                return true;
                            board[i][j] = '.';
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }
    public static boolean isPossible(char[][] board, int row, int col, int value)
    {
        for(int i = 0; i < 9; i++)
        {
            if(board[i][col] == value)
                return false;
            if(board[row][i] == value)
                return false;
            
            if(board[(3 * (row / 3) + (i / 3))][3 * (col / 3) + (i % 3)] == value)
                return false;
        }
        return true;
    }
}