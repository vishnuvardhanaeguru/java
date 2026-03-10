import java.util.Arrays;

public class FallingPath {

    public int minFallingPathsum(int[][] matrix) {

        int n = matrix.length;
        int dp[] = matrix[0].clone();

        for (int i = 1; i < n; i++) {

            int temp[] = new int[n];

            for (int j = 0; j < n; j++) {

                int left = dp[j];
                int mid = dp[j];
                int right = dp[j];

                if (j - 1 >= 0) {
                    left = dp[j - 1];
                }

                if (j + 1 < n) {
                    right = dp[j + 1];
                }

                temp[j] = matrix[i][j] + Math.min(left, Math.min(mid, right));
            }

            dp = temp;
        }

        return Arrays.stream(dp).min().orElse(Integer.MAX_VALUE);
    }

    public static void main(String[] args) {

        int matrix[][] = {
                {2, 1, 3},
                {6, 5, 4},
                {7, 8, 9}
        };

        FallingPath fp = new FallingPath();
        System.out.println(fp.minFallingPathsum(matrix));
    }
}