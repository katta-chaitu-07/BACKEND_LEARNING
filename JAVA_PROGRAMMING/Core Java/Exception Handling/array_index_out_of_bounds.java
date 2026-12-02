

public class  array_index_out_of_bounds{

    public static void main(String args[])
    {
        try{

            int arr[] = {10,20,30};

            System.out.println(arr[10]);
        }
        catch(ArrayIndexOutOfBoundsException a)
        {
            System.out.println("array index out of bounds , accessing not possible ");

            System.out.println(a.getMessage());
        }
        finally
        {
            System.out.println("Program completed");
        }
    }
    
}
