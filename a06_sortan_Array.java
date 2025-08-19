import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class a06_sortan_Array {

    public static void insert(List<Integer> list,int temp){
        if(list.size()==0||list.get(list.size()-1)<=temp){
            list.add(temp);
            return;
        }
        int val=list.remove(list.size()-1);
        insert(list,temp);
        list.add(val);

    }

    public static void sort(List<Integer> list){
        if(list.size()<=1){
            return ;
        }
        int temp=list.remove(list.size()-1);
        sort(list);
        insert(list,temp);
    }
    public static void main(String[] args){
        List<Integer> list=new ArrayList<>(Arrays.asList(5,3,2));
        sort(list);
        System.out.println(list);

    }
}
