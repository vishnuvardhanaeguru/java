public class dp {
    static int perfectSum(int arr[], int target) {
        int n = arr.length;
        int dp[][] = new int[n + 1][target + 1];
        for (int i = 0; i <= n; i++) {
            dp[i][0] = 1;
        }
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= target; j++) {
                if (arr[i - 1] <= j) {
                    dp[i][j] = dp[i - 1][j] + dp[i - 1][j - arr[i - 1]];
                } else {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }
        return dp[n][target];
    }
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 3};
        int target = 6;
        System.out.println(perfectSum(arr, target));
    }
}
