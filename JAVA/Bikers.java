import java.util.*;
class Bikers
{
    public static void main(String args[])
    {
        double b1,b2,b3,b4,b5,avg;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the speed of 1 st biker");
        b1=sc.nextDouble();
        System.out.println("Enter the speed of 2 nd biker");
        b2=sc.nextDouble();
        System.out.println("Enter the speed of 3 rd biker");
        b3=sc.nextDouble();
        System.out.println("Enter the speed of 4 th biker");
        b4=sc.nextDouble();
        System.out.println("Enter the speed of 5 th biker");
        b5=sc.nextDouble();
        avg=(b1+b2+b3+b4+b5)/5;
        if(b1>avg)
        System.out.println("biker 1 is qualified in a race with "+b1+" speed");
        if(b2>avg)
        System.out.println("biker 2 is qualified in a race with "+b2+" speed");
        if(b3>avg)
        System.out.println("biker 3 is qualified in a race with "+b3+" speed");
        if(b4>avg)
        System.out.println("biker 4 is qualified in a race with "+b4+" speed");
        if(b5>avg)
        System.out.println("biker 5 is qualified in a race with"+b5+" speed");
    }
}