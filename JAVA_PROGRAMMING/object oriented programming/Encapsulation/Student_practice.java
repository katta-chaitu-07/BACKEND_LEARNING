package Encapsulation;

class main
{
    private int marks;

    private String name;

    public int marks_getter()
    {
        return marks;
    }

    public String name_getter()
    {
        return name;
    }

    public void marks_setter(int marks)
    {
        if((marks > 0) && (marks <= 100 ))
        {
            this.marks = marks;

            System.out.println("Updataion is successfull");
        }
        else 
        {
            System.out.println("Updating the marks is not possible ");
        }
    }
}

public class Student_practice {
    
    public void main(String args[])
    {
        main m1 = new main();

        System.out.println(m1.marks_getter());

        System.out.println(m1.name_getter());

        m1.marks_setter(95);

        m1.marks_setter(150);

        System.out.println(m1.marks_getter());
    }
}
