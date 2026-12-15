class Ascending extends Thread
{
    public void run()
    {
        for(int i=1; i<=10; i++)
        {
            System.out.println("Ascending : " + i);
        }
    }
}

class Decending extends Thread
{
    public void run()
    {
        for(int i=10; i>=1; i--)
        {
            System.out.println("Decending : "+i);
        }
    }
}

public class MultiThreadEx_2 {

    public static void main(String args[])
    {
        Ascending a1 = new Ascending();

        Decending d1 = new Decending();

        a1.start();

        d1.start();
    }
    
}
