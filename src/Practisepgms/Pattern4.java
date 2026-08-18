package Practisepgms;

public class Pattern4 {

	public static void main(String[] args)
	{
		Pattern4 p=new Pattern4();
		int n=6;
		p.Pattern4(n);
	}
	public static void Pattern4(int n)
	{
		for(int i=1;i<=n;i++)
		{
			for(int j=i;j<=n;j++)
			{
				System.out.print("*");
			}
			System.out.println();
		}
	}
}
