package Practisepgms;

import java.util.Scanner;

public class Countfreq {

	public static void main(String[] args) 
	{
		int n;
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		int arr[]=new int[n];
		int visited[]=new int[n];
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
			if(arr[j]==arr[i]) {
			count++;
			visited[j]=1;
		}
		}
		System.out.println(arr[i]+": "+count);
	}
}
}
