class Solution {
    public int numIslands(char[][] grid) 
    {
        int row = grid.length;
        int col = grid[0].length;
        int count = 0;
        for(int i = 0; i < row; i++)
        {
            for(int j = 0; j < col; j++)
            {
                if(grid[i][j] == '1')
                {
                    count++;
                    checkIsland(grid, i, j, row, col);
                }
            }
        }

        return count;
    }
    static void checkIsland(char grid [][], int i, int j, int row, int col)
    {
        if(i >= row || j >= col || i < 0 || j < 0 || grid[i][j] == '0')
            return;
        
        grid[i][j] = '0';
        checkIsland(grid, i - 1, j, row, col); // up
        checkIsland(grid, i + 1, j, row, col); // down
        checkIsland(grid, i, j - 1, row, col); // left
        checkIsland(grid, i, j + 1, row, col); // right

    }
}