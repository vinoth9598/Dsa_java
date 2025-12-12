package Set;
import java.util.*;
public class HashSetDemo {

    public static void main(String[] args){
        HashSet <String> emails = new HashSet<>();

        emails.add("a@gmail.com");
        emails.add("b@gmail.com");
        emails.add("c@gmail.com");
        emails.add("b@gmail.com");

        System.out.println(emails);

        emails.remove("b@gmail.com");
        System.out.println(emails.contains("a@gmail.com"));

    }
}
