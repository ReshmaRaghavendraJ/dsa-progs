package Practisepgms;

public class Countnodigits {

	public static void main(String[] args) 
	{
		int num=-45;
		Countnodigits c=new Countnodigits();
		c.Countdigits(num);
	}
	public static void Countdigits(int num)
	{
		int count=0;
		while(num>0)
		{
			count++;
			num=num/10;
		}
		System.out.println("Total number of digits:"+count);
	}
}
