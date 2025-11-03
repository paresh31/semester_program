class Constuctor
{
	int age;
	Constuctor()
	{
		this.age=40;
	}
	Constuctor(int age)
	{
		this.age=age;
	}            
	void show(){
		System.out.println("age : "+age);
	}
}
public class ConstructorOverload{
	public static void main(String[] args){
		Constuctor s=new Constuctor();
		s.show();
		Constuctor s1=new Constuctor(10);
		s1.show();
	}
}
	