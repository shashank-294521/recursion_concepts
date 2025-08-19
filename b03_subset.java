import java.util.ArrayList;
import java.util.List;

public class b03_subset {

    public static void subset(int [] nums,int index,List<Integer> list,List<List<Integer>> list1){
        if(index==nums.length){
            list1.add(new ArrayList<>(list));
            return ;
        }
        list.add(nums[index]);
        subset(nums, index+1, list, list1);

        list.remove(list.size()-1);
        subset(nums, index+1, list, list1);
    }


    public static void main(String[] args) {
        int[] arr={1,2,3};
        List<Integer> list=new ArrayList<>();
        List<List<Integer>> list1=new ArrayList<>();
        subset(arr,0,list,list1);
        for(List<Integer> lists:list1){
            System.out.println(lists);
        }

    }
}
