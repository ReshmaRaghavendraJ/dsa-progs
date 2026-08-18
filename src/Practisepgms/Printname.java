package Practisepgms;

public class Printname 
{
	public static void main(String[] args) 
	{
		int count=3;
		Printname p=new Printname();
		p.Printyourname(count);
	}
	public static void Printyourname(int count)
	{	
		if(count==0)
		return ;
		System.out.print("Reshma ");
		count--;
		Printyourname(count);
	}
}

