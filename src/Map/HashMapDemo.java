package Map;

import java.util.*;

public class HashMapDemo {
    public static void main(String[] args){
        HashMap <Integer, String> map = new HashMap<>();

        map.put(1, "Vino");
        map.put(2, "Arun");
        map.put(3, "Kumar");

        map.put(2, "Devi");
        map.remove(3);

        System.out.println("Keys :" + map.keySet());

    }
}
