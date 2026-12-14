class Solution {
    public int countPyramids(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        int[][] matrix = new int[n][m];

        for(int i = n-1; i>=0; i--){
            for(int j = 0; j<m; j++){

                if(grid[i][j] == 1){
                    if(i == n-1 || j == 0 || j == m-1){
                        matrix[i][j] = 1;
                    }
                    else if(j > 0 && j+1 < m){
                        matrix[i][j] = 1 + Math.min(matrix[i+1][j], Math.min(matrix[i+1][j+1], matrix[i+1][j-1]));
                    }
                }
            }
        }

        int[][] matrix2 = new int[n][m];

        for(int i = 0; i<n; i++){
            for(int j = 0; j<m; j++){
                if(grid[i][j] == 1){
                    if(i == 0 || j == 0 || j == m-1){
                        matrix2[i][j] = 1;
                    }
                    else if(j > 0 && j+1 < m){
                        matrix2[i][j] = 1 + Math.min(matrix2[i-1][j], Math.min(matrix2[i-1][j+1], matrix2[i-1][j-1]));
                    }
                }
            }
        }

        int count = 0;

        for(int i = n-1; i>=0; i--){
            for(int j = 0; j<m; j++){
                // if(matrix[i][j] != 0) count += matrix[i][j] - 1;
                // if(matrix2[i][j] != 0) count += matrix2[i][j] - 1;
                if (matrix[i][j] > 0) count += matrix[i][j] - 1;
                if (matrix2[i][j] > 0) count += matrix2[i][j] - 1;
            }
        }

        return count;
    }
}