import java.util.ArrayList;
import java.util.List;

public class a05_printfiboseries {

    public static int fibo(int n){
        if(n==0){
            return 0;
        }
        if(n==1){
            return 1;
        }
        return fibo(n-1)+fibo(n-2);

    }
    public static void fiboList(int n){
        List<Integer> list=new ArrayList<>();
        for(int i=0;i<n;i++){
            list.add(fibo(i));
        }
        System.out.println(list);
    }



    public static void main(String[] args) {
        int n=10;
        fiboList(n);

    }
}
