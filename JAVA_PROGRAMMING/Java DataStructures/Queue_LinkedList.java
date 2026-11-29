import java.util.Queue;

import java.util.LinkedList;

import java.util.Collections;

public class Queue_LinkedList {
    
    public static void main()
    {
        Queue<Integer> queue = new LinkedList<>();

        System.out.println("Queue implementation using LinkedList ");
        // insert an element into the queue

        System.out.println("---------------------------------------");

        System.out.println("offer() method -> used for insertion element ");

        queue.offer(10);

        queue.offer(20);

        queue.offer(30);

        queue.offer(40);

        queue.offer(50);

        System.out.println(queue);

        System.out.println("------------------------------------------");

        System.out.println("peek() method -> returns the front element in the queue without deleting");

        System.out.println(queue.peek());


        // poll() method used to remove element from the front of the queue

        System.out.println("------------------------------------------");

        System.out.println("poll() method -> used to remove the front element in the queue : ");

        queue.poll();

        System.out.println(queue);


        System.out.println("-------------------------------------------------");

        System.out.println("size() method -> size of the queue : " + queue.size());

        
        System.out.println("iterating methods : " );

        for(Object x : queue)
        {
            System.out.println(x);
        }

        System.out.println("isEmpty() : checks whether the queue is empty or not ");

        System.out.println(queue.isEmpty());



    }
}
