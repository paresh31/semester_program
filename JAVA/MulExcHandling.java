import java.io.*;
import java.util.Scanner;
public class MulExcHandling 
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
            String y = "Aditya";
            System.out.println("Enter any index in : "+y);
            int i=sc.nextInt();
            char z = y.charAt(i);
            System.out.println("character at index "+i+" is : "+z);
            File file = new File("C://fileee.txt"); 
            FileReader fr = new FileReader(file);
        }
        catch(ArithmeticException x)
        {
            System.out.println("Can't divide by zero");
        }
        catch(StringIndexOutOfBoundsException x)
        {
            System.out.println("Out of Index Exception");
        }
        catch(FileNotFoundException x)
        {
            System.out.println("File not found");
        }
        catch(Exception x)
        {
            System.out.println("Some Other exception");
        }  
        finally
        {
            System.out.println("Program Ended");
        }
    }
}