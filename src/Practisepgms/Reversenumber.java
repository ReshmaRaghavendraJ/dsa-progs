package Practisepgms;

public class Reversenumber {

	public static void main(String[] args)
	{
		int num=10400;
		Reversenumber r=new Reversenumber();
		int rev=r.Reversenumber(num);
		System.out.println("Reverse of number is:"+rev);
	}
	public static int Reversenumber(int num)
	{
		int temp;
		int rev=0;
		while(num>0)
		{
			temp=num%10;
		
			num=num/10;
			rev=temp+rev*10;
		}
		return rev;
	}
}
