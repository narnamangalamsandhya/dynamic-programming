/*ex:arr[]=[1,2,3,3],target=6
output=3
explanation:[1,2,3],[1,2,3],[3,3]
counting no of subsets in giiven array that matches exactly to the given sum or target
example
arr=[2,4,6,1]
sum=6

possibity1
sub arr[0,1]

possibility2
sub arr[2]
count=2*/


public class Countofsubset {
static int perfectsum(int[] arr,int target){
    int n=arr.length;
    int[][] dp=new int[n+1][target+1];
    dp[0][0]=1;
    for(int i=1;i<=n;i++){
        for(int j=0;j<=target;j++){
          dp[i][j]=dp[i-1][j];
          if(j>=arr[i-1]){
            dp[i][j]+=dp[i-1][j-arr[i-1]];
          }
        }
    }
    return dp[n][target];
}
    public static void main(String[] args){

        int[] arr={1,2,3,2,5,4,3};
        int target=9;
        System.out.println(perfectsum(arr,target));
    }
    
}
