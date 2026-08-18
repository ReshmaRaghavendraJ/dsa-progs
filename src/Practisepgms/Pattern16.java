package Practisepgms;

public class Pattern16 {

	public static void main(String[] args) 
	{
		int n=4;
		Pattern16 p=new Pattern16();
		p.Pattern16(n);
	}
	public static void Pattern16(int n)
	{
		for(int i=1;i<=n;i++)
		{
			int k=65;
			for(int sp=0;sp<n-i;sp++)
			{
				System.out.print(" ");
			}
			for(int j=1;j<=2*i-1;j++)
			{
				if(j<=i)
				{
				char c=(char)k;
				System.out.print(c);
				++k;
				}
				else
				{
					k=k-2;
					char c=(char)k;
					System.out.print(c);
					k++;
				}
			}
			System.out.println();
		}
	}
}
