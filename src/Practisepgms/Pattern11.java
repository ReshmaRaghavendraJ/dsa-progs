package Practisepgms;

public class Pattern11 {

	public static void main(String[] args) 
	{
		int n=4;
		Pattern11 p=new Pattern11();
		p.Pattern11(n);
	}
	
	public static void Pattern11(int n)
	{
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print(j);
			}
			for(int sp=1;sp<=2*(n-i);sp++)
			{
				System.out.print(" ");
			}
			for(int k=i;k>=1;k--)
			{
				System.out.print(k);
			}
			System.out.println();
			
		}	
	}
}
