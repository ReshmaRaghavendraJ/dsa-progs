package Practisepgms;

public class Pattern14 {

	public static void main(String[] args) 
	{
		int n=5;
		Pattern14 p=new Pattern14();
		p.Pattern14(n);
	}
	public static void Pattern14(int n)
	{
	
		for(int i=1;i<=n;i++)
		{
			int k=65;
			for(int j=n;j>=i;j--)
			{
				char c=(char)k;
				System.out.print(c);
				k=k+1;
			}
			System.out.println();
		}
	}

}
