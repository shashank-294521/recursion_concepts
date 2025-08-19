import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class b06_subsetofstring_noduplicates {

    public static void subsetwithoutduplicates(String str,int index, List<Character> list, List<List<Character>> list1){
        list1.add(new ArrayList<>(list));
        for(int i=index;i<str.length();i++){
            if(i>index&&str.charAt(i-1)==str.charAt(i)){
                continue;
            }
            list.add(str.charAt(i));
            subsetwithoutduplicates(str, i+1, list, list1);
            list.remove(list.size()-1);
        }
    }
    public static void main(String[] args) {
        String str="ABA";
        char[] string=str.toCharArray();
        Arrays.sort(string);
        String str1=new String(string);
        List<List<Character>> list1=new ArrayList<>();
        subsetwithoutduplicates(str1, 0, new ArrayList<Character>(), list1);
        for(List<Character> list:list1){
            System.out.println(list);
        }

    }
}
