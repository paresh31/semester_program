import java.util.*; 
class PersonDetails
{
	char gender;
	String name; 
	int age;  
	float salary;
	float bonous_salary;
	String qualification;
	String branch;
	void personal()
	{
		Scanner sc=new Scanner(System.in); 
		System.out.println("Enter Name :"); 
		name=sc.nextLine(); 
		System.out.println("Enter Age :"); 
		age=sc.nextInt(); 
		System.out.println("Enter Gender :"); 
		gender=sc.next().charAt(0);
		System.out.println("Enter salary :");
        salary=sc.nextFloat();
		System.out.println("Enter Bonous salary :");
        bonous_salary=sc.nextFloat();
	}
	void qualification()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Qualification :");
		qualification=sc.nextLine();
		System.out.println("Enter Branch :");
		branch=sc.nextLine();
	}
	void print()
	{
		System.out.println("Name : "+name);
		System.out.println("Age : "+age);
		System.out.println("Gender : "+gender);
		System.out.println("Salary : "+salary);
		System.out.println("Bonous Salary : "+bonous_salary);
		System.out.println("Qualification : "+qualification);
		System.out.println("Branch : "+branch);
	}
}
class PerDetails
{
	public static void main(String[] args)
	{
		PersonDetails p=new PersonDetails(); 
		p.personal();
		p.qualification();
		p.print();
	}
}
	

