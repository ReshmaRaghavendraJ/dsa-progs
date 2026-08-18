package Practisepgms;

public class GCD {

	public static void main(String[] args) 
	{
		int num1=9;
		int num2=12;
		GCD g=new GCD();
		g.GCDnumber(num1,num2);
	}
	public static void GCDnumber (int num1,int num2)
	{
		int temp=0;
		for(int i=1;i<=num1;i++)
		{
			if(num1%i==0 && num2%i==0)
			{
				temp=i;
			}
		}
		System.out.println(temp);
	}
}
