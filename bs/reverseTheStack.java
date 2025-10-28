package bs;
import java.util.Stack;

public class reverseTheStack {
    public void A(Stack<Integer> st){
        if(!st.isEmpty()){
            int temp = st.pop();
            A(st);
            ins(st, temp);
        }
    }
    public void ins(Stack<Integer> st, int temp){
        if(st.isEmpty()){
            st.push(temp);
            return;
        }

        int val = st.pop();
        ins(st, temp);
        st.push(val);
    }
}
