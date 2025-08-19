public class a02_printN_1 {

    public static void printN_1(int n){
        if(n==1){
            System.out.println(n);
            return ;
        }
        System.out.println(n); // print 7 then call printN_1(6) and then 6 will print then call printN_1(5)................
        printN_1(n-1);

    }
    public static void main(String[] args) {
        int n=10;
        printN_1(n);

    }
}
