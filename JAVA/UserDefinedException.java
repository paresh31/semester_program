import java.io.*;
import java.util.Scanner;
class MyException extends Exception 
{
}
public class UserDefinedException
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
			throw new MyException();
		}
		catch (MyException x) 
        {
			System.out.println("This is  a User defined Exception");
			System.out.println(x.getMessage());
		}
		catch(StringIndexOutOfBoundsException x)
        {
            System.out.println("Out of Index Exception");
        }
		catch(ArithmeticException x)
        {
            System.out.println("Can't divide by zero");
			System.out.println("Built-in Exception");
        }
        catch(Exception x)
        {
            System.out.println("Some Other exception");
        }
        finally
        {
            System.out.println("Program ended");
        }
	}
}
