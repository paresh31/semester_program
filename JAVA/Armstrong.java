import java.util.*;
import java.lang.*;
class Armstrong
{
    public static void main(String args[])
    {
        int n,r,temp,sum=0,rem;
        System.out.println("Enter a value");
        Scanner sc=new Scanner(System.in);
        n=sc.nextInt();
        temp=n;
        while(temp!=0)
        {
            rem=temp%10;
            sum=sum+(rem*rem*rem);
            temp=temp/10;
        }
        if(sum==n)
        System.out.println(n+" is a Armstrong number");
        else
        System.out.println(n+" is not an Armstrong number");
    }
}