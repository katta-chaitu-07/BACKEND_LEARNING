import java.util.PriorityQueue;

import java.util.Collections;

public class Priority_Queue_Desc {

    public static void main(String args[])
    {
       
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        pq.add(1);

        pq.add(27);

        pq.add(15);

        pq.add(5);

        pq.add(17);

        pq.add(30);

        pq.add(12);

        pq.add(7);

        pq.offer(50);

        System.out.println(pq.peek());

        System.out.println("----------------------------------------------");

       while(!pq.isEmpty())
       {
          System.out.println(pq.poll());
       }
    }
    
}
