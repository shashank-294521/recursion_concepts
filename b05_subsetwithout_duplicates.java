
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class b05_subsetwithout_duplicates {

public static  void subsetswithoutdublicates(int[] arr, int index,List<Integer> list,List<List<Integer>> list1){
        list1.add(new ArrayList<>(list));

        for(int i=index;i<arr.length;i++){
            if(i>index&&arr[i-1]==arr[i]){
                continue;
            }
            list.add(arr[i]);
            subsetswithoutdublicates(arr, i+1, list, list1);
            list.remove(list.size()-1);
        }
    }

    public static void main(String[] args) {
        int[] arr={1,2,3};
        Arrays.sort(arr);
        List<List<Integer>> list1=new ArrayList<>();
      subsetswithoutdublicates(arr,0, new ArrayList<>(), list1);

      for(List<Integer> list:list1){
        System.out.println(list);
      }

    }
}
