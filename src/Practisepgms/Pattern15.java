package Practisepgms;

public class Pattern15 {

	public static void main(String[] args) 
	{
		int n=5;
		Pattern15 p=new Pattern15();
		p.Pattern15(n);
	}
	public static void Pattern15(int n)
	{
		int k=65;
		for(int i=1;i<=n;i++)
		{
			
			for(int j=1;j<=i;j++)
			{
				char c=(char)k;
				System.out.print(c);
			}
			k++;
			System.out.println();
			
		}
	}
}
