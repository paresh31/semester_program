import java.util.*;
class binary
{
	public static void main(String args[])
	{
		int i,low,high,mid,n,key;
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter size of the array : ");
		n=sc.nextInt();
		int a[]=new int[n];
		System.out.println("Enter "+n+" elements in the array : ");
		for(i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("Enter the element to search : ");
		key=sc.nextInt();
		low=0;
		high=n-1;
		mid=(low+high)/2;
		int flag=0;
		int pos=0;
		while(low<=high)
		{
			if(key==a[mid])
			{
				flag=1;
				pos=mid+1;
				break;
			}
			else if(key<a[mid])
			{
				high=mid-1;
			}
			else if(key>a[mid])
			{
				low=mid+1;
			}
			mid=(low+high)/2;
		}
		if(flag==1)
		{
			System.out.println(key+" found at position : "+pos);
		}
		else
		{
			System.out.println(key+" not found ");
		}		
	}
}
