package Practisepgms;

public class Printnnumbers
{
	public static void main(String[] args)
	{
		int n=4;
		Printnnumbers p=new Printnnumbers();
		p.Printnno(n);
	}
	public static void Printnno(int n)
	{
		if(n==0)
		return;
		Printnno(n-1);
		System.out.print(n+" ");
	}
}
