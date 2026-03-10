/* count unique paths in a grid
input:m=2,n=3
output:3
*/
class Unique{
    static int uniquepaths(int m,int n){
        int[] dp=new int[n];
        dp[0]=1;
        for(int i=0;i<m;i++){
            for(int j=1;j<n;j++){
                dp[j]=dp[j]+dp[j-1];
            }
        }
        return dp[n-1];
    }
    public static void main(String[] args){
        int res=uniquepaths(4,4);
        System.out.println(res);
    }
}

/* grid size:3,3
dp[ 0  1    1   ]
    0  1  2 

    for(int i=0;i<m;i++){
            for(int j=1;j<n;j++){
                dp[j]=dp[j]+dp[j-1];
            }
        }
            when i=0:
iteration 1:
i=0 0<3 true
j=1 1<3 true
dp[j]=dp[j]+dp[j-1];
dp[1]=dp[1]+dp[1-1];
       0+1=1
dp[1]=1
iteration 2:
i=0 0<3 true
j=2 2<3 true
dp[j]=dp[j]+dp[j-1];
dp[2]=dp[2]+dp[2-1]
       0+1=1
iteration 3:
i=0 0<3 true
j=3 3<3 true false

dp[1   1    1]


       */