package ArrayList;
import java.util.ArrayList;
import java.util.Collections;
public class ArrayListDemo {

    public static void main(String[] args){
        ArrayList<String> names = new ArrayList<>();
        names.add("vinoth");
        names.add("Arun");
        names.add("Dinesh");

        names.remove("Arun");
        System.out.println("Contains Dinesh :" + names.contains("Dinesh"));

        Collections.sort(names);
        System.out.println("Sorted : " + names);
    }
}
