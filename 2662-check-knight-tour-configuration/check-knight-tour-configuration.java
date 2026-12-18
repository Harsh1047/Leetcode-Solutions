class Solution {
    public boolean checkValidGrid(int[][] grid) {
        if (grid[0][0] != 0) {
            return false;
        }
        return helper(0 , 0, grid, 0,  grid.length);
    }

    boolean helper(int row, int col, int[][] grid, int n, int len) {
        if (n == grid.length * grid.length - 1) {
            return true;
        }

        if (row - 2 >= 0 && col - 1 >= 0) {
            if (grid[row - 2][col - 1] == n + 1) {
                return helper(row - 2, col - 1, grid, n + 1, len);
            }
        }

        if (row - 2 >= 0 && col + 1 < len) {
            if (grid[row - 2][col + 1] == n + 1) {
                return helper(row - 2, col + 1, grid, n + 1, len);
            }
        
        }

        if (row + 2 < len && col - 1 >= 0) {
            if (grid[row + 2][col - 1] == n + 1) {
                return helper(row + 2, col - 1, grid, n + 1, len);
            }
        
        }

        if (row + 2 < len && col + 1 < len) {
            if (grid[row + 2][col + 1] == n + 1) {
                return helper(row + 2, col + 1, grid, n + 1, len);
            }
        
        }

        if (row - 1 >= 0 && col - 2 >= 0) {
            if (grid[row - 1][col - 2] == n + 1) {
                return helper(row - 1, col - 2, grid, n + 1, len);
            }
        
        }

        if (row - 1 >= 0 && col + 2 < len) {
            if (grid[row - 1][col + 2] == n + 1) {
                return helper(row - 1, col + 2, grid, n + 1, len);
            }
        
        }

        if (row + 1 < len && col - 2 >= 0) {
            if (grid[row + 1][col - 2] == n + 1) {
                return helper(row + 1, col - 2, grid, n + 1, len);
            }
        
        }

        if (row + 1 < len && col + 2 < len) {
            if (grid[row + 1][col + 2] == n + 1) {
                return helper(row + 1, col + 2, grid, n + 1, len);
            }
        
        }
        return false;
    }
}
