
class Sample {
	protected int year = 2023;
	protected void printYear() {
		System.out.println("Its "+year+" !!");
	}
}
public class Test 
{
	public static void main(String[] args) {
		Sample sample = new Sample();
		System.out.println(sample.year);
		sample.printYear();
	}
}
