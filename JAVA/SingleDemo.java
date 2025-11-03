class Bike
{
    String model;
    public void speed()
    {
        System.out.println("This top speed of "+model+" is 350 kilometer per hour...");
    }
}
class Model extends Bike
{
    public void name()
    {
        System.out.println("The name of the bike is: "+model);
    }
}
class SingleDemo
{
    public static void main(String[] args)
    {
        Model m1 = new Model();
        m1.model = "Yahama R6";
        m1.name();
        m1.speed();
        
    }
}
