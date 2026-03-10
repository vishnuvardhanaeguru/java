public class traingledp {
    public static int mintotal(int[][] traingle){
        int n=traingle.length;
        int dp[]=new int[n];
        for(int j=0;j<n;j++){
            dp[j]=traingle[n-1][j];
        }
        for(int i=n-2;i>=0;i--){
            for(int j=0;j<=i;j++){
                dp[j]=Math.min(dp[j], dp[j+1])+traingle[i][j];
            }
        }
        return dp[0];
    }
    public static void main(String[] args) {
        int traingle[][]={{2},{3,4},{6,5,7},{4,1,8,3}};
        System.out.println(mintotal(traingle));
    }
}
