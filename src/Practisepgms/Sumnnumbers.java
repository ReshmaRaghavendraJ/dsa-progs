package Practisepgms;

public class Sumnnumbers {

	public static void main(String[] args) 
	{
		int n=5;
		Sumnnumbers s=new Sumnnumbers();
		System.out.println(s.Sumno(n));
	}
	public static int Sumno(int n)
	{
		if(n==1)
		{
		return 1;
		}
		return n+Sumno(n-1);
	}
}
