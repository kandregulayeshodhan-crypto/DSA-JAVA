class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;

        int[][] ans = new int[n][n];

        // Step 1: Rotate into new matrix
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                ans[j][n-1-i] = matrix[i][j];
            }
        }

        // Step 2: Copy back
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                matrix[i][j] = ans[i][j];
            }
        }
    }
}