package Practisepgms;

import java.util.HashMap;
import java.util.Scanner;

public class Hashmapnumber {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		System.out.println("Enter numbers:");
		int arr[]=new int[n];
		for(int i=0;i<n;i++)
		{
		arr[i]=sc.nextInt();
		}
		HashMap<Integer,Integer>mp=new HashMap<>();
		
		for(int i=0;i<n;i++)
		{
			int freq=0;
			int key=arr[i];
			if(mp.containsKey(key))
			freq=mp.get(key);
			freq++;
			mp.put(key, freq);
		}
		
		int q;
		q=sc.nextInt();
		while(q>0)
		{
			int number;
			number=sc.nextInt();
			if(mp.containsKey(number))
			System.out.println(mp.get(number));
			else
			System.out.println(0);
			q--;
		}
	}
}
