class Fact
{
	public static int fact(int num)
	{
		if(num==0||num==1){
			return 1;
		}
		else{
			return num*fact(num-1);
		}
}
public static void main(String[] args){
	int n=5;
	System.out.println("factorial of " +n+  " is " +fact(n));
}
}