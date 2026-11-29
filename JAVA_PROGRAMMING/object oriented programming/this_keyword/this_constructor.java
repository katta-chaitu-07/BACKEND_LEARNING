class emp
{
    int id;

    String name;

    double salary;

    emp()
    {
        this(0,"unknown",0.0);
    }

    emp(int id, String name , double salary)
    {
        this.id = id;

        this.name = name;

        this.salary = salary;
    }

    void emp_details()
    {
        System.out.println("Employee id : " + id);

        System.out.println("Employee name : "+ name);

        System.out.println("Employee salary : " + salary);
    }
}

class this_constructor
{
    public static void main(String args[])
    {
        emp e1 = new emp();

        e1.emp_details();

        emp e2 = new emp(1,"Chaitu",50000);

        e2.emp_details();


    }
}