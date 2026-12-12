class Mythread implements Runnable{

    public void run()
    {
        System.out.println("Thread is created using the Runnable interface ...!");
    }
}
class RunnableInterface
{
    public static void main(String args[])
    {
        Mythread t1 = new Mythread();

        t1.run();
    }
}