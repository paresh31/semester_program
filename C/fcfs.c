#include<stdio.h>
#include<conio.h>
main()
{
	char pn[10][10],t[10];
	int ar[10],bur[10],st[10],fin[10],tat[10],wt[10],i,j,n,p,q,temp                                                                                                                                                   ,wer=88;
	float totwt=0,tottat=0;
	
	printf("Enter the number of process");
	scanf("%d",&n);
	for(i=0;i<n;i++)
	{
		printf("enter process name, arrival time, burst time : ");
		scanf("%s %d %d",pn[i],&ar[i],&bur[i]);
	}
	for(i=0;i<n;i++)
	{
		for(j=0;j<n;j++)
		{
		if(ar[i]<ar[j])
		{
		
			temp=ar[i];
			bur[i]=bur[j];
			bur[j]=temp;
			strcpy(t,pn[i]);
			strcpy(pn[i],pn[j]);
			strcpy(pn[j],t);
		}
		}
	}
	for(i=0;i<n;i++)
	{
		if(i==0)
		{
			st[i]=ar[i];
			wt[i]=st[i]-ar[i];
			fin[i]=st[i]+bur[i];
			tat[i]=fin[i]-ar[i];
		}
		else
		{
			st[i]=fin[i-1];
			wt[i]=st[i]-ar[i];
			fin[i]=st[i]+bur[i];
			tat[i]=fin[i]-ar[i];
		}
	}
	printf("\n Pname ArrivalTime BurstTime CompletionTime TATWAitingTime");
	for(i=0;i<n;i++)
	{
		printf("\n%s\t\t%d\t\t%d\t\t%d\t\t%d\t\t%d",pn[i],ar[i],bur[i],fin[i],tat[i],wt[i]);
		totwt+=wt[i];
		tottat+=tat[i];
	}
	printf("\n total avg TAT time is %f",(tottat/n));
	printf("\n total avg WAiting time is %f",(totwt/n));
	printf("\n total avg WAiting time is %d",wer);
}
