package Practisepgms;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Hashmapfreqcount {

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		int n;
		n=sc.nextInt();
		int minfreq=n;
		int minelement=0;
		int maxfreq=0;
		int maxelement=0;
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
		for(Map.Entry<Integer,Integer> entry:mp.entrySet())
		{
			 int frequency=entry.getValue();
			 int element=entry.getKey();
			 if(frequency>maxfreq)
			{
				maxfreq=frequency;
				maxelement=element;
			}
			 if(frequency<minfreq)
			 {
				 minfreq=frequency;
				 minelement=element;
			 }
		}
		System.out.println("Minfrequency:"+" "+minfreq+" "+minelement);
		System.out.println("Maxfrequency:"+" "+maxfreq+" "+maxelement);
		
	}
}
