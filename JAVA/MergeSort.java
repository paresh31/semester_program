import java.util.*;
class MergeSort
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
System.out.print(a[i]+" ");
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
ms(a,first,mid); //first sublist
ms(a,mid+1,last); //second sublist
merge(a,first,mid,last); //merging two sublists
}
}
void merge(int a[],int first,int mid,int last)
{
int i,h,j,k;
int b[]=new int[50];
h=first; //index in first subarray a[first:mid]
i=first; //index in local array b[]
j=mid+1; //index in second subarray a[mid+1:last]
while((h<=mid)&&(j<=last))
{
if(a[h]<=a[j]) //smaller value present in left sublist
{ //copy smaller value to b
b[i]=a[h];
h++;
}
else //smaller value present in right sublist
{
b[i]=a[j];
j++;
}
i++;
}
if(h>mid)
{
for(k=j;k<=last;k++) //copy remining elements,if any of second subarray to b
{
b[i]=a[k];
i++;
}
}
else
{
for(k=h;k<=mid;k++) //copy remining elements,if any of first subarray to b
{
b[i]=a[k];
i++;
}
}
for(k=first;k<=last;k++)
a[k]=b[k]; //copy b[] back to a[]
}
}
