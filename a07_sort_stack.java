import java.util.Arrays;
import java.util.Stack;

public class a07_sort_stack {

    public static void insert(Stack<Integer> st,int temp){
        if(st.size()==0||st.peek()<=temp){
            st.push(temp);
            return;
        }
        int val=st.peek();
        st.pop();
        insert(st,temp);
        st.push(val);
    }

    public static void sort(Stack<Integer> st){
        if(st.size()==1){

            return ;
        }
        int temp=st.peek();
        st.pop();
        sort(st);
        insert(st,temp);
    }
    public static void main(String[] args){
        Stack<Integer> stack=new Stack<>();
        stack.addAll(Arrays.asList(5,6,3,2,7,1,9));

        sort(stack);
        System.out.println(stack);

    }
}
