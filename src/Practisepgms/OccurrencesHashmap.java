package Practisepgms;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class OccurrencesHashmap {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<n;i++)
		{
			arr[i]=sc.nextInt();
		}
		HashMap<Integer,Integer> mp=new HashMap<>();
		
		for(int i=0;i<n;i++)
		{
			int key=arr[i];
			int freq=0;
			if(mp.containsKey(key))
			freq=mp.get(key);
			freq++;
			mp.put(key, freq);
		}
		for(Map.Entry<Integer,Integer> entry:mp.entrySet())
		{
			System.out.println(entry.getKey()+": "+entry.getValue());
		}
	}
}
