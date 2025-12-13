package Queue;

import java.util.PriorityQueue;

public class PriorityQueueDemo {

    public static void main(String[] args){
        PriorityQueue <Integer> pq = new PriorityQueue<>();

        pq.add(20);
        pq.add(5);
        pq.add(15);

        System.out.println("Min Element :" + pq.peek());
        pq.poll();
        System.out.println("After Remove :" + pq);
    }
}
