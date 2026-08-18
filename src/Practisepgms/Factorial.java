package Practisepgms;

public class Factorial {

	public static void main(String[] args) 
	{
		int n=5;
		Factorial f=new Factorial();
		System.out.println(f.Fact(n));
	}
	public static int Fact(int n)
	{
		if(n==0)
		return 1;
		else
		return n*Fact(n-1);
	}
}
