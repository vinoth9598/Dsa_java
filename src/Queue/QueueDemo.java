package Queue;
import java.util.*;
public class QueueDemo {

    public static void main(String[] args){
        Queue <String> q = new LinkedList<>();

        q.add("Vino");
        q.add("Arun");
        q.add("Kumar");

        System.out.println("Queue :"+ q);
        System.out.println("Next :" + q.peek());
        q.poll();
        System.out.println("After serving : " + q);
    }
}
