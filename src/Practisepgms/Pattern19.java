package Practisepgms;

public class Pattern19 {

	public static void main(String[] args) 
	{
		int n=5;
		Pattern19 p=new Pattern19();
		p.Pattern19(n);
	}
	public static void Pattern19(int n)
	{
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print("*");
			}
			for(int sp=i;sp<=n*2-(i+1);sp++)
			{
				System.out.print(" ");
			}
			for(int k=1;k<=i;k++)
			{
				System.out.print("*");
			}
			System.out.println();
		}
		for(int o=1;o<=n-1;o++)
		{
		for(int l=o;l<=n-1;l++)
		{
			System.out.print("*");
		}
		for(int sp1=0;sp1<=(2*o)-1;sp1++)
		{
			System.out.print(" ");
		}
		for(int p=o;p<=n-1;p++)
		{
			System.out.print("*");
		}
		System.out.println();
		}
	}

}
