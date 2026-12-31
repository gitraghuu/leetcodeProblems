class Solution 
{
    public boolean exist(char[][] board, String word) 
    {
        int m = board.length;
        int n = board[0].length;

        int idx = 0;
        for(int i = 0; i < m; i++)
        {
            for(int j = 0; j < n; j++)
            {
                if(board[i][j] == word.charAt(idx))
                {
                    if(search(board, word, i, j, idx, m, n))
                        return true;
                }
            }
        }
        return false;
    }
    public boolean search(char arr[][], String word, int row, int col, int idx, int m, int n)
    {
        if(idx == word.length())
            return true;
        
        if(row < 0 || col < 0 || row == m || col == n || arr[row][col] != word.charAt(idx) || arr[row][col] == '!')
            return false;
        char ch = arr[row][col];
        arr[row][col] = '!';

        boolean top = search(arr, word, row - 1, col, idx + 1, m, n);
        boolean right = search(arr, word, row, col + 1, idx + 1, m, n);
        boolean bottom = search(arr, word, row + 1, col, idx + 1, m, n);
        boolean left = search(arr, word, row, col - 1, idx + 1, m, n);

        arr[row][col] = ch;

        return top || right || bottom || left;

    }
}