import java.util.*;

class Hashmap
{
    public static void main(String args[])
    {
        HashMap<Integer,String> map = new HashMap<>();

        // insert the element into the map

        System.out.println("-----------------------------------------");

        System.out.println("Put() -> for insertion ");

        map.put(1,"chaitu");

        map.put(2,"Chandu");

        map.put(3,"Nithin");

        map.put(4,"RamaRao");

        System.out.println(map);


        System.out.println("------------------------------------");

        System.out.println("remove() -> used to remove the key pair from the map ");

        map.remove(3);

        System.out.println(map);

        System.out.println("--------------------------------------------------");

        System.out.println("size() -> returns the size of the map / number of elements in the map");

        System.out.println(map.size());


        System.out.println("------------------------------------------");

        System.out.println("isEmpty() -> returns true is the map is empty otherwise false ");

        System.out.println(map.isEmpty());

        System.out.println("-----------------------------------------------");

        System.out.println("keySet() -> used to return the all the keys in the map ");

        System.out.println(map.keySet());


        System.out.println("values() -> used to return the values from the map ");

        System.out.println(map.values());



        System.out.println("-------------------------------------------------------");

        System.out.println("Iteration ");

        for(Object x : map.keySet())
        {
            System.out.println(x);
        }
    }
}