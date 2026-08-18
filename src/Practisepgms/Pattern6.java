package Practisepgms;

public class Pattern6 {

	public static void main(String[] args)
	{
		Pattern6 p=new Pattern6();
		int n=5;
		p.Pattern6(n);
	}
	
	public static void Pattern6(int n)
	{
		for(int i=0;i<=n-1;i++)
		{
			for(int sp=n-1;sp>i;sp--)
			{
				System.out.print(" ");	
			}
			for(int j=0;j<i*2+1;j++)
			{
				System.out.print("*");
			}
			System.out.println();
		}
	}
}
