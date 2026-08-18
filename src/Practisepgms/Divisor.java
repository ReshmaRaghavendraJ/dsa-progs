package Practisepgms;

public class Divisor {

	public static void main(String[] args) 
	{
		int num=36;
		Divisor d=new Divisor();
		d.Divisornumber(num);
	}
	public static void Divisornumber(int num)
	{
		for(int i=1;i<=num;i++)
		{
			if(num%i==0)
			{
				System.out.println(i);
			}
		}
	}
}
