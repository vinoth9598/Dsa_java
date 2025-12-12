package ArrayList;

import java.util.* ;
public class StackDemo {

    public static void main(String[] args){
        Stack<String> st = new Stack<>();

        st.push("page1");
        st.push("page2");
        st.push("page3");
        System.out.println(st);

        st.pop();
        System.out.println(st);

        System.out.println(st.peek());

    }
}
