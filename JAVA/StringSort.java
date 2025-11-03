import java.util.*; 
public class StringSort
{
    public static void main(String[] input)
    {
        int i,j,n; 
        String temp;
        Scanner scan=new Scanner(System.in); 
        String names[]=new String[20]; 
        System.out.println("Enter number of Strings : "); 
        n=scan.nextInt(); 
        System.out.println("Enter the Strings:"); 
        for(i=0;i<n;i++)
        {
            names[i]=scan.next();
        }
            for(i=0;i<n-1;i++)
        {
            for(j=0;j<n-i-1;j++)
            {
                if(names[j].compareTo(names[j+1])>0)
                {
                    temp=names[j]; 
                    names[j]=names[j+1];
                    names[j+1]=temp;
                }
            }
        }
        System.out.println("\nStrings after sorting : "); 
        for(i=0;i<n;i++)
        {
            System.out.println(names[i]);
        }
    }
}
