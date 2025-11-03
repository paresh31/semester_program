import java.util.Scanner;
public class ExcHandling 
{
    public static void main(String args[])
    {  
        try
        {  
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter a");
            int a=sc.nextInt();
            System.out.println("Enter b");
            int b=sc.nextInt();
            int c=a/b; 
            System.out.println(a+"/"+b+" = "+c);
        }
        catch(ArithmeticException x)
        {
            System.out.println("Can't divide by zero");
        }  
        finally
        {
            System.out.println("Program Ended");
        }
    }
    
}
