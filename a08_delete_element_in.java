import java.util.Arrays;
import java.util.Stack;

public class a08_delete_element_in {

public static void position(Stack<Integer> st){
    if(st.isEmpty()){
        return ;
    }
    int n=st.size();
    int key=(n/2)+1;
    delete(st,key);
}
public static void delete(Stack<Integer> st,int key){
    if(key==1){
        st.pop();
        return;
    }
    int temp=st.peek();
    st.pop();
    delete(st,key-1);
    st.push(temp);

}
    public static void main(String[] args) {
        Stack<Integer> stack=new Stack<>();
        stack.addAll(Arrays.asList(1,2,3,4,5,6,7));
        position(stack);
        System.out.println(stack);
        
    }
}
