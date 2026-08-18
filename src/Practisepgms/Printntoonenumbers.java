package Practisepgms;

public class Printntoonenumbers {

	public static void main(String[] args)
	{
		int n=4;
		Printntoonenumbers p=new Printntoonenumbers();
		p.Printnos(n);
	}
	public static void Printnos(int n)
	{
			if(n==0)
			return;
			System.out.print(n+" ");
			n--;
			Printnos(n);
	}
}
