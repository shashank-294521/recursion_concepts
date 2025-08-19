public class a01_print1_n {
    public static void  printuptoN(int n){
        if(n==0){ //base case
            return ;
        }
         
         printuptoN(n-1); //hypothisis
         System.out.println(n); //induction phase     first print n-1 then print(n-1) then again print(n-1) then print 7  like this print(n-1) 6 7
          
    }
    public static void main(String[] args) {
        int n=10;
        printuptoN(n);
    }
}
