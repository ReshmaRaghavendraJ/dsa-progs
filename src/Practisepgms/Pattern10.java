package Practisepgms;

public class Pattern10 {

	public static void main(String[] args) 
	{
		int n=5;
		Pattern10 p=new Pattern10();
		p.Pattern10(n);
	}
	public static void Pattern10(int n)
	{
		for(int i=1;i<=n;i++)
		{
			int a;
				if(i%2==1)
				{
					a=1;
				}	
				else
				{
					a=0;
				}
				for(int j=1;j<=i;j++)
				{
					System.out.print(a);
					if(a==1)
					{
						a=0;
					}
					else
					{
						a=1;
					}
				}
			System.out.println();
		}
	}
}
	

