import java.util.*;
class Rectangle
{
    int l,b;
    Rectangle(int l,int b)
    {
        this.l=l;
        this.b=b;
    }
    public int area()
    {
        return(l*b);
    }
}
class Cube extends Rectangle
{
    int h;
    Cube(int l,int b,int h)
    {
        super(l,b);
        this.h=h;
    }
    public int area()
    {
        int a1=super.area();
        System.out.println("Area of rectanglr is: "+a1);
        return(l*b*h);
    }
}
class SuperDemo
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter length");
        int l=sc.nextInt();
        System.out.println("Enter breadth");
        int b=sc.nextInt();
        System.out.println("Enter height");
        int h=sc.nextInt();
        Cube c=new Cube(l,b,h);
        int a1=c.area();
        System.out.println("Area of the cube is : "+a1);
    }
}