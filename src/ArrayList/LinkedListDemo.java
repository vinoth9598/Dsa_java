package ArrayList;

import java.util.Collections;
import java.util.LinkedList;

public class LinkedListDemo {

    public static void main(String[] args){
        LinkedList<Integer> list = new LinkedList <>();
        list.addFirst(10);
        list.addLast(30);
        list.add(1,20);

        System.out.println(list);

        System.out.println("Reversed:");
        Collections.reverse(list);
        System.out.println(list);

        list.removeFirst();
        System.out.println(list);
        list.removeLast();
        System.out.println(list);




    }
}
