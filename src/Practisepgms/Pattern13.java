package Practisepgms;

public class Pattern13 {

	public static void main(String[] args) 
	{
		int n=5;
		Pattern13 p=new Pattern13();
		p.Pattern13(n);
	}
	public static void Pattern13(int n)
	{
		for(int i=1;i<=n;i++)
		{
			int k=65;
			for(int j=1;j<=i;j++)
			{
				char c=(char)k;
				System.out.print(c);
				k=k+1;
			}
			System.out.println();
		}
	}
}
