package ds.test;

import ds.priorityqueue.HeapPQ;
import ds.priorityqueue.PriorityType;

public class PQTest {
    
    public static void main (String[] args) {
        HeapPQ<Integer> pq = new HeapPQ<>(PriorityType.MAX);

        pq.add(10, 100);
        pq.add(5, 110);
        
        System.out.println(pq);
    }
}
