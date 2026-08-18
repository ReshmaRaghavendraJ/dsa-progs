package Practisepgms;

public class Prime {

	public static void main(String[] args) 
	{
		int num=num =10;
		Prime p=new Prime();
		if(p.Primenumber(num))
		{
			System.out.println("It is a Prime Number");
		}
		else
		{
			System.out.println("Not a Prime number");
		}
	}
	public static boolean Primenumber(int num)
	{
		int count=0;
		for(int i=1;i<=num;i++)
		{
			if(num%i==0)
			{
				count++;
				System.out.println(i);
			}
		}
		System.out.println("Total Count "+count);
		if(count==2)
		{
			return true;
		}
		else
		{
			return false;
		}
	}
}
