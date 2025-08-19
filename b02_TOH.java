public class b02_TOH {
    public static void toh(int n,char s,char h, char d){
        if(n==1){
            System.out.println("Move disk from peg "+s+" to peg "+d);
            return;
        }
        toh(n-1,s,d,h);
        System.out.println("move disk from peg "+s+" to peg "+d);
        toh(n-1,h,s,d);
    }
    public static void main(String[] args) {
        int n=7;
        toh(n, 'A', 'B', 'C');

        int total=(int)Math.pow(2,n);
        System.out.println("Total number of moves: "+(total-1));
    }
}
