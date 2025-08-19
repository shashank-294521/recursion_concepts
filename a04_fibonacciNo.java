
public class a04_fibonacciNo {

    public static int fibo(int n){
        if(n==0){
            return 0;
        }
        if(n==1){
            return 1 ;
        }
        return fibo(n-1)+fibo(n-2);
    }

    public static int fiboiterative(int n){
        int prev2=0;
        int prev1=1;
        int curr=0;
        for(int i=2;i<n;i++){
            curr=prev1+prev2;
            prev2=prev1;
            prev1=curr;
        }
        return curr;
    }

    public static void main(String[] agrs){
        int n=10;
        int res=fibo(n);  //o(2^n) time complexity  for more than 40 n   and 1 based indexing 
        System.out.println(res);
        int res2=fiboiterative(n);  //o(n) time complexity   and 0 based indexing 
        System.out.println(res2);
        
        
    }
}
