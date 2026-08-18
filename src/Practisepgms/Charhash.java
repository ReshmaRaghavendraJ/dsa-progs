package Practisepgms;

import java.util.Scanner;

public class Charhash {

	public static void main(String[] args) 
	{
		Scanner s=new Scanner(System.in);
		System.out.println("Enter String:");
		String sname=s.next();
		int hash[]=new int[26];
		for(int i=0;i<sname.length();i++)
		{
			hash[sname.charAt(i)-'a']+=1;
		}
		int q;
		System.out.println("Enter query number:");
		q=s.nextInt();
		while(q>0)
		{
		char c=s.next().charAt(0);
		System.out.print(hash[c-'a']);
		q--;
		}
	}

}
