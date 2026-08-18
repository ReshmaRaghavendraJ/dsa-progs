package Practisepgms;

public class Pattern18 {

	public static void main(String[] args)
	{
		int n=5;
		Pattern18 p=new Pattern18();
		p.Pattern18(n);
	}
	public static void Pattern18(int n)
	{
		for(int i=1;i<=n;i++)
		{
			for(int j=0;j<=n-i;j++)
			{
				System.out.print("*");
			}
			for(int sp=n;sp>n-(2*i)+2;sp--)
			{
				System.out.print(" ");
			}
			for(int k=0;k<=n-i;k++)
			{
				System.out.print("*");
			}
			System.out.println();
		}
		for(int o=1;o<=n;o++)
		{
			for(int p=1;p<=o;p++)
			{
				System.out.print("*");
			}
			for(int sp=1;sp<=2*n-(2*o);sp++)
			{
				System.out.print(" ");
			}
			for(int q=1;q<=o;q++)
			{
				System.out.print("*");
			}
			System.out.println();
		}
	}
}
