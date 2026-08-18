package Practisepgms;

public class Pattern9 {

	public static void main(String[] args) 
	{
		Pattern9 p= new Pattern9();
		int n=5;
		int m=4;
		p.Pattern9(n,m);
	}
	
	public static void Pattern9(int n,int m)
	{
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print("*");
			}
			System.out.println();
		}
		for(int k=1;k<=m;k++)
		{
			for(int l=m;l>=k;l--)
			{
				System.out.print("*");
			}
			System.out.println();
		}
	}

}
