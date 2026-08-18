package Practisepgms;

public class Fibonacci {

	public static void main(String[] args) 
	{
		int n=4;
		Fibonacci f=new Fibonacci();
		int result=f.Fibonaccinumber(n);
		System.out.print(result+" ");
	}
	public static int Fibonaccinumber(int n)
	{
		if(n<=1)
		return n;
		
		int last=Fibonaccinumber(n-1);
		int slast=Fibonaccinumber(n-2);
		return last+slast;
	}
}
