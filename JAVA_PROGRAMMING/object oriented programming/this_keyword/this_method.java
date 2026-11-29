

// this is a keyword 

//-> when the class members and method parameter are same , the jvm might confuse between members & parameter

// so , this (keyword ) used to differeniate the instance members from parameter 


// by using this keyword we can call the current object method

class student
{
    String name;

    double percentage;

    student(String name , double percentage)
    {
        this.name = name; // used to point the current class member

        this.percentage = percentage;
    }

    void display_details()
    {
        System.out.println("Student name : " + name);

        System.out.println("Student percentage : " + percentage);
    }

    void display()
    {
        this.display_details();
    }
}

class this_method
{
    public static void main(String args[])
    {
        student s1 = new student("chaitu", 96.75);

        s1.display();

        student s2 = new student("Rahul" , 95.84);

        s2.display();
    }
}