class Solution 
{
public:
bool search(vector<vector<char>> &arr, string word, int row, int col, int idx, int m, int n)
{
    if(idx == (int)word.size())
        return true;
    
    if(row < 0 || col < 0 || row >= m || col >= n || arr[row][col] != word[idx] || arr[row][col] == '!')
        return false;
    
    char ch = arr[row][col];
    arr[row][col] = '!';

    bool top = search(arr, word, row - 1, col, idx + 1, m, n);
    bool right = search(arr, word, row, col + 1, idx + 1, m, n);
    bool bottom = search(arr, word, row + 1, col, idx + 1, m, n);
    bool left = search(arr, word, row, col - 1, idx + 1, m, n);

    arr[row][col] = ch;

    return top || right || bottom || left;

}
    bool exist(vector<vector<char>>& board, string word)
    {
        int m = board.size();
        int n = board[0].size();

        int idx = 0;
        for(int i = 0; i < m; i++)
        {
            for(int j = 0; j < n; j++)
            {
                if(board[i][j] == word[idx])
                {
                    if(search(board, word, i, j, idx, m, n))
                        return true;
                }
            }
        }
        return false;
    }

};