class Mytask extends Thread
{
    @Override
    public void run()
    {
        System.out.println("Thread started Running .... !");
    }
}
class thread
{
    public static void main(String args[])
    {
        Mytask t1 = new Mytask();

        t1.start();
    }
}