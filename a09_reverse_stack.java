import java.util.Arrays;
import java.util.Stack;

public class a09_reverse_stack {

    public static void reverse(Stack<Integer> st){
        if(st.size()==0){
            return ;
        }
        int temp=st.peek();
        st.pop();
        reverse(st);
        insertbottom(st, temp);
    }
    public static void  insertbottom(Stack<Integer> st,int k){
        if(st.size()==0){
            st.push(k);
            return;
        }
        int temp=st.pop();
        insertbottom(st, k);
        st.push(temp);

    }
    public static void main(String[] args) {
        Stack<Integer> stack=new Stack<>();
        stack.addAll(Arrays.asList(1,2,3,4,5,6,7));
        reverse(stack);
        System.out.println(stack);
    }
}
