package Set;

import java.util.*;

public class TreeSetDemo {

    public static void main(String[] args){
        TreeSet <Integer> set = new TreeSet<>(Arrays.asList(10,5, 20, 7));

        System.out.println("Sorted :" + set);
        System.out.println("Min :" + set.first());
        System.out.println("Max :" + set.last());

        System.out.println("contains check :"+ set.contains(10));
        System.out.println("remove check :"+ set.remove(20));
    }
}
