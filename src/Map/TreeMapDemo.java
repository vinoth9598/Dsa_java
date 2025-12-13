package Map;
import java.util.*;
public class TreeMapDemo {

    public static void main(String[] args){
        TreeMap <Integer, String> map =new TreeMap<>();

        map.put(100, "Laptop");
        map.put(50, "Mouse");
        map.put(200, "Keyword");

        System.out.println("Sorted keys :" + map);

        String next = "Hello world welcome to java and welcome world ";
        wordFrequency(next);

    }

    public static void wordFrequency(String word){
        String[] words = word.split(" ");
        HashMap <String, Integer> freq = new HashMap<>();

        for(String w : words){
            freq.put(w, freq.getOrDefault(w, 0)+1);

            System.out.println(freq);
        }
    }
}
