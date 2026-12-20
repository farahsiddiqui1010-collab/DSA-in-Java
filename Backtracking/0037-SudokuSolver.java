class Solution {
    public void solveSudoku(char[][] board)
    {
        solve(board);
    }

    public boolean solve(char[][] board)
    {
        for(int i = 0; i < 9; i++)
        {
            for(int j = 0; j < 9; j++)
            {
                if(board[i][j] == '.')
                {
                    for(char n = '1'; n <= '9'; n++)
                    {
                        if(isValid(board, i, j, n))
                        {
                            board[i][j] = n;

                            if(solve(board))
                            {
                                return true;
                            }
                            else
                            {
                                board[i][j] = '.';
                            }
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isValid(char[][] board,
                           int i, int j, char n)
    {
        for(int x = 0; x < 9; x++)
        {
            if(board[x][j] == n ||
               board[i][x] == n)
            {
                return false;
            }
        }

        int r = (i / 3) * 3;
        int c = (j / 3) * 3;

        for(int a = r; a < r+3; a++)
        {
            for(int b = c; b < c+3; b++)
            {
                if(board[a][b] == n)
                {
                    return false;
                }
            }
        }

        return true;
    }
}
