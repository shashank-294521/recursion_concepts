import java.util.ArrayList;
import java.util.List;

public class b04_substring {

    public static void  subsequence(String str, int index, List<Character> list){
        // base case
        if(index==str.length()){
            System.out.println(list);
            return;
        }
        // inclusion phase include
        list.add(str.charAt(index));
        subsequence(str, index+1, list);

        // exclusion phase exclude - backtrack 
        list.remove(list.size()-1);
        subsequence(str, index+1,list);
    }
    public static void main(String[] args) {
        String str="ABC";
        List<Character> list=new ArrayList<>();
        subsequence(str,0,list);
        

    }
}
