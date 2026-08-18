package Practisepgms;

public class Pattern7 {

	public static void main(String[] args) 
	{
		int n=5;
		Pattern7 p= new Pattern7();
		p.Pattern7(n);
	}
	
	public static void Pattern7(int n)
	{
		for(int i=0;i<=n-1;i++)
		{
			for(int sp=1;sp<=i;sp++)
			{
				System.out.print(" ");
			}
			for(int j=i;j<n*2-i-1;j++)
			{
				System.out.print("*");
			}
			
			System.out.println();
		
		
		}
	}
}
