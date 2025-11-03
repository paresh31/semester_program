import java.util.*;
class BubbleSort
{
	public static void main(String args[])
    {
        int i,j,n;
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter size of the array : ");
		n=sc.nextInt();
		int a[]=new int[n+1];
		System.out.println("Enter "+n+" elements in the array : ");
		for(i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
		}
        for(i=0;i<n;i++)
        {
            for(j=0;j<n-i;j++)
            {
                if(a[j]>a[j+1])
                {
                    int t=a[j];
                    a[j]=a[j+1];
                    a[j+1]=t;
                }
            }
        }
        System.out.println("Elements after sorting : ");
        for(i=0;i<n;i++)
        {
            System.out.print(a[i+1]+" ");
        }
    }
}