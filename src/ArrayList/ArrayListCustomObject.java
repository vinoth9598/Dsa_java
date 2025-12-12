package ArrayList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class ArrayListCustomObject {

    public static void main(String args[]){
        ArrayList<Student> list = new ArrayList<>();

        list.add(new Student(1, "Vino", 78));
        list.add(new Student(2, "Arun", 45));
        list.add(new Student(3, "Meera", 90));

        System.out.println("Marks > 50");
        list.stream().filter(s -> s.marks >50).forEach(System.out::println);

        Student topper = Collections.max(list, Comparator.comparing(s->s.marks));
        System.out.println(topper);

        list.sort(Comparator.comparing(s -> s.name));
        System.out.println("Sorted by name :"+ list);
    }
}

class Student{
    int id;
    String name ;
    int marks ;

    Student (int id, String name , int marks){
        this.id = id ;
        this.name =name ;
        this.marks = marks ;
    }

    public String toString(){
        return id + " - " + name + " : " + marks ;
    }
}
