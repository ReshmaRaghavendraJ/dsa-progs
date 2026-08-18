package Practisepgms;

public class Pattern17 {

	public static void main(String[] args)
	{
		int n=5;
		Pattern17 p=new Pattern17();
		p.Pattern17(n);
	}
	public static void Pattern17(int n)
	{

		for(int i=1;i<=n;i++)
		{
			int k=65+(n-i);
			for(int j=1;j<=i;j++)
			{
				char c=(char)k;
				System.out.print(c+" ");
				k++;
			}
			System.out.println();
		}
	}
}
