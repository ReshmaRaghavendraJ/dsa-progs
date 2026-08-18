package Practisepgms;

import java.util.regex.Pattern;

public class Pattern1 {

	public static void main(String[] args) 
	{
		Pattern1 p=new Pattern1();
		int n=5;
		p.Pattern1(n);
	}
	
	public void Pattern1(int n)
	{
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<=i;j++)
			{
				System.out.print("*");
			}
			System.out.println();
		}
		
	}

}
