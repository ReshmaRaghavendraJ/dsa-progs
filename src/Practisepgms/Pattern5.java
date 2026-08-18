package Practisepgms;

public class Pattern5 {

	public static void main(String[] args)
	{
		int n=5;
		Pattern5 p=new Pattern5();
		p.Pattern5(n);
	}
	public static void Pattern5(int n)
	{
		for(int i=0;i<=n-1;i++)
		{
			for(int j=1;j<=n-i;j++)
			{
				System.out.print(j);
			}
			System.out.println();
		}
	}

}
