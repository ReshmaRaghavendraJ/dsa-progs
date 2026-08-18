package Practisepgms;

import java.util.Scanner;

public class Highlowfreq {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		int n;
		n=sc.nextInt();
		int arr[]=new int[n];
		int visited[]=new int[n];
		int maxfreq=0;
		int minfreq=n;
		int maxelement=0;
		int minelement=0;
		for(int i=0;i<n;i++)
		{
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<n;i++)
		{
			if(visited[i]==1)
			{
				continue;
			}
			int count=0;
			for(int j=0;j<n;j++)
			{
			if(arr[j]==arr[i])
			{
			count++;
			visited[j]=1;
			}
		}
			if(count>maxfreq)
			{
				maxfreq=count;
				maxelement=arr[i];
			}
			if(count<minfreq)
			{
				minfreq=count;
				minelement=arr[i];
			}
			System.out.println(arr[i]+":"+count);	
		
	}
		System.out.println("maxfrequency is: "+maxfreq+" "+maxelement);
		System.out.println("minfrequency is: "+minfreq+" "+minelement);
	}
}

