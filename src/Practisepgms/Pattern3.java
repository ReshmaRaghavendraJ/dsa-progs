package Practisepgms;

public class Pattern3 {

	public static void main(String[] args) 
	{
		Pattern3 p=new Pattern3();
		int n=6;
		p.Pattern3(n);
	}
	
	public static void Pattern3(int n)
	{
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print(i);
			}
			System.out.println();
		}
	}
}
