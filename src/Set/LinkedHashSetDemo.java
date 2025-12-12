package Set;
import java.util.*;
public class LinkedHashSetDemo {

    public static void main(String[] args){
        LinkedHashSet <Integer> st = new LinkedHashSet<>();
        st.add(10);
        st.add(20);
        st.add(10);

        System.out.println("Insertion order :" +st);
    }
}
