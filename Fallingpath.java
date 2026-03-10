/*falling path problem
matrix
2 1 3
6 5 4 
7 8 9
mini falling path:1->5->7
result:13
*/
class Fallingpath {

    public int minfallingpathsum(int[][] matrix) {

        int n = matrix.length;
        int[] dp = matrix[0].clone();

        for (int i = 1; i < n; i++) {
            int[] temp = new int[n];

            for (int j = 0; j < n; j++) {

                int up = dp[j];
                int left = j > 0 ? dp[j - 1] : Integer.MAX_VALUE;
                int right = j < n - 1 ? dp[j + 1] : Integer.MAX_VALUE;

                temp[j] = matrix[i][j] + Math.min(up, Math.min(left, right));
            }

            dp = temp;
        }

        int ans = Integer.MAX_VALUE;

        for (int x : dp)
            ans = Math.min(ans, x);

        return ans;
    }
    public static void main(String[] args) {        Fallingpath obj = new Fallingpath();
        int[][] matrix = {
                {2, 1, 3},
                {6, 5, 4},
                {7, 8, 9}
        };
        int result = obj.minfallingpathsum(matrix);
        System.out.println("Minimum Falling Path Sum = " + result);
    }
}