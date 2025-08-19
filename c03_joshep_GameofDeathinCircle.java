import java.util.ArrayList;
import java.util.List;

public class c03_joshep_GameofDeathinCircle {

//     Problem Statement

// N people are standing in a circle (numbered 1, 2, 3, ... N).

// Starting from person 1, we count people in the circle.

// Every k-th person is eliminated.

// The counting continues from the next person.

// This process repeats until only one person survives.

// The task is to find the position of the safe person (the survivor).

    public static void gameofdeath(List<Integer> list, int k,int index){
        if(list.size()==1){
            System.out.println("the person who lives or the saviour is: "+list.get(0));
            return ;
        }
        index=(index+k)%list.size();
        list.remove(index);
        gameofdeath(list, k, index);
    }
    public static void main(String[] args){
        int n=40;
        int k=7;
        List<Integer> list=new ArrayList<>();
        for(int i=1;i<=n;i++){
            list.add(i);
        }
        gameofdeath(list,k-1,0);
    }
}
