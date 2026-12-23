package prefix_sum;

import java.util.*;

public class MatrixBlockSum {

    public static int[][] matrixBlockSum(int[][] mat, int k) {

        int n = mat.length;
        int m = mat[0].length;

        int[][] prefixSum = new int[n + 1][m + 1];
        int[][] res = new int[n][m];

        // calculate 2d prefix sum
        for (int i = 1; i <=n; i++) {
            for (int j = 1; j <=m; j++) {
                prefixSum[i][j] = mat[i-1][j-1] + prefixSum[i - 1][j] + prefixSum[i][j - 1] - prefixSum[i - 1][j - 1];
            }
        }

        // calculate resultant matrix
        for (int i = 0; i < n; i++) {

            int rowStart = Math.max(i - k, 0);
            int rowEnd = Math.min(i + k, n - 1);

            for (int j = 0; j < m; j++) {
                int colStart = Math.max(j - k, 0);
                int colEnd = Math.min(j + k, m - 1);

                res[i][j] = prefixSum[rowEnd + 1][colEnd + 1] - prefixSum[rowStart][colEnd + 1] -
                        prefixSum[rowEnd + 1][colStart] + prefixSum[rowStart][colStart];
            }
        }

        return res;
    }

    public static void main(String[] args) {
        int[][] mat = {
                { 1, 2, 3 },
                { 4, 5, 6 },
                { 7, 8, 9 }
        };

        int k = 1;

        int[][] res = matrixBlockSum(mat, k);

        for (int[] row : res) {
            System.out.println(Arrays.toString(row));
        }
    }
}
