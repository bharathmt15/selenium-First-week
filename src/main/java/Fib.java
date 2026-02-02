public class Fib {
    static int count = 0;
    public static int fibo(int n){
        count++;
        int [] dp = new int[n+1];
        dp[0] = 0;
        dp[1] = 1;
        for(int i=2; i<n;i++){
            dp[i] = dp[i-1]+dp[i-2];
        }
        return  dp[n];
     }
    public static void main(String[] args) {

        System.out.println(fibo(5));
        System.out.println("Count = " + count);
    }
}
