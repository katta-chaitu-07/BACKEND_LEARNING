import java.util.Set;

import java.util.HashSet;

import java.util.Collections;

public class Hash_set {

    public static void main(String args[])
    {
        Set<Integer> set = new HashSet<>();

        System.out.println("---------------------------------------");

        System.out.println("Set implementation using Hashset in Java ");

        System.out.println("add() -> used to add the elements into the set ");

        set.add(10);

        set.add(20);

        set.add(30);

        set.add(40);

        set.add(50);

        System.out.println("Set does not allow the duplicate elements : ");

        set.add(10);

        set.add(30);

        System.out.println(set);

        System.out.println("--------------------------------------------");

        System.out.println("remove() -> used to remove element from the set : ");

        set.remove(10);

        System.out.println(set);

        System.out.println("-----------------------------------------");

        System.out.println("isEmpty() -> used to check whether the set is empty or not : " + set.isEmpty());

        System.out.println("------------------------------------------");

        System.out.println("size() -> display the size / number of elements in the set : " + set.size());

        System.out.println("----------------------------------------------");

        System.out.println("contains() -> checks whether the element is exist in the set or not " + set.contains(10));

        System.out.println("-------------------------------------------------");

        System.out.println("Iterating the set elements ");

        for(Object x : set)
        {
            System.out.println(x);
        }
    }
    
}
