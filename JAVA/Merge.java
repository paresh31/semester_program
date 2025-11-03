import java.util.*;
class Merge
{
    public static void main(String []args)
    {
        int n, i;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of integers to sort:");
        n=sc.nextInt();
        int a[] = new int[n];
        System.out.println("Enter the elements:");
        for (i = 0; i < n; i++)
        a[i] = sc.nextInt();
        Method m= new Method();
        m.ms(a,0,n-1);
        System.out.println("Array after sorting");
        for(i=0;i<n;i++)
        System.out.println(a[i]+" ");
    }
}
class Method
{
    void ms(int a[],int first,int last)
    {
        int mid;
        if(first<last)
        {
            mid=(first+last)/2;
            ms(a,first,mid);
            ms(a,mid+1,last);
            merge(a,first,mid,last);
        }
    }
    void merge(int a[],int first,int mid,int last)
    {
        int i,h,j,k;
        int b[]=new int[50];
        h=first;
        i=first;
        j=mid+1;
        while((h<=mid)&&(j<=last))
    {
        if(a[h]<=a[j])
        {
            b[i]=a[h];
            h++;
        }
        else
        {
            b[i]=a[j];
            j++;
        }
        i++;
    }
    if(h>mid)
    {
        for(k=j;k<=last;k++)
        {
            b[i]=a[k];
            i++;
        }
    }
    else
    {
        for(k=h;k<=mid;k++)
        {
            b[i]=a[k];
            i++;
        }
    }
    for(k=first;k<=last;k++)
    a[k]=b[k];
    }
}
