import java.util.PriorityQueue;

import java.util.Collections;

public class Priority_Queue {

    public static void main(String args[])
    {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.offer(40);

        pq.offer(30);

        pq.offer(5);

        pq.offer(10);

        pq.offer(47);

        pq.offer(33);

        pq.offer(55);

        //retrives the front element in the queue
        System.out.println(pq.peek());

        // checks whether the queue is empty or not  
        System.out.println(pq.isEmpty());

        // removes the fist small element from the queue
        System.out.println(pq.poll());

        System.out.println(pq.peek());

        
        // here the priority queue does not follow the order while in iteration
        for(Object x : pq)
        {
            System.out.println(x + " ");
        }

        System.out.println("------------------------------");

        pq.add(40);

        pq.add(1);

        pq.add(9);

        pq.add(27);

        for(int i=0; i<= pq.size(); i++)
        {
            System.out.println(pq.poll() + " ");
        }
    }
    
}
