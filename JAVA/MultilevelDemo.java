import java.util.*;
class College
{
    String name;
    public void college_name()
    {
        System.out.println("I study in "+name);
    }
}
class Branch extends College
{
    String br_name;
    public void branch_name()
    {
        System.out.println("I belongs to "+br_name+" branch");
    }
}
class Rollnumber extends Branch
{
    String roll_number;
    public void roll()
    {
        System.out.println("My Roll Number is : "+roll_number);
    }
}
class MultilevelDemo
{
    public static void main(String[] args)
    {
        Rollnumber r = new Rollnumber();
        r.name = "Aditya Engineering College";
        r.br_name = "AI & ML";
        r.roll_number = "22A91A6141";
        r.college_name();
        r.branch_name();
        r.roll();
    }
}
