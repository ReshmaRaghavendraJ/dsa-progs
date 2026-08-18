package Practisepgms;

public class Pattern8 {

	public static void main(String[] args) 
	{
		Pattern8 p=new Pattern8();
		int n=5;
		int m=5;
		p.Pattern8(n,m);
	}
	public static void Pattern8(int n,int m)
	{	
		for(int i=0;i<=n-1;i++)
		{
			for(int sp=i;sp<n-1;sp++)
			{
				System.out.print(" ");
			}
			for(int j=0;j<i*2+1;j++)
			{
			System.out.print("*");
			}
			System.out.println();
		}
		
		for(int k=0;k<=m-1;k++)
		{
			for(int sp1=0;sp1<k;sp1++)
			{
				System.out.print(" ");
			}
			for(int l=k;l<m*2-k-1;l++)
			{
				System.out.print("*");
			}
			System.out.println();
		}
	}
}
