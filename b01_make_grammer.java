public class b01_make_grammer {
    // leetcode 779

    public static int grammer(int n,int k){
        if(n==1&&k==1){
            return 0;
        }
        int mid=(int)(Math.pow(2,n-1 ))/2;
        if(k<=mid){
            return grammer(n-1,k);
        }
        else{
            return 1-grammer(n-1,k-mid);
        }
    }
    public static void main(String[] args) {
        int k=3;
        int n=4;
        int res=grammer(n,k);
        System.out.println(res);
    }
}
