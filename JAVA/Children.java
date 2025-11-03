package package2;
import package1.Sample;
public class Children extends Sample 
{
    void helper()
    {
        System.out.println(year);
        printYear();
        System.out.println(Sample.title);
    }
    public static void main(String[] args)
    {
        Children child = new Children();
        child.helper();
    }
}