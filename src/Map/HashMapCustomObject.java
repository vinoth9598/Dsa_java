package Map;
import java.util.*;
public class HashMapCustomObject {
    public static void main(String[] args){
        HashMap <Integer, Stud> map = new HashMap<>();
        map.put(1, new Stud(1, "vino", 80));
        map.put(2, new Stud(2, "Devi", 90));

        System.out.println(map.get(1));
        map.replace(2, new Stud(2, "Devi", 95));

        map.remove(1);
        map.forEach((k,v)-> System.out.println(k + " => " + v));

    }
}

class Stud{
    int id ;
    String name ;
    int marks ;

    Stud(int id, String name, int marks){
        this.id = id ;
        this.name = name ;
        this.marks = marks ;
    }

    public String toString(){
        return id + " " + name + " " + marks ;
    }
}
