class student
{
    int id;

    String name;

    double percentage;


    void studentDetails()
    {
        System.out.println(id);
        System.out.println(name);
        System.out.println(percentage);
    }
}

class display extends student
{
    display()
    {
        System.out.println("child class .... !");
    }
}

public class singleInheritance
{
    public static void main(String args[])
    {
        display d1 = new display();

        d1.id =1;

        d1.name = "Chaitu";

        d1.percentage = 97.66;

        d1.studentDetails();
    }

}