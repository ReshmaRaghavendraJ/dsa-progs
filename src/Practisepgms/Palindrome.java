package Practisepgms;

public class Palindrome {

	public static void main(String[] args) 
	{
		int num=7789;
		Palindrome p=new Palindrome();
		p.Palindromes(num);
	}
	public static void Palindromes(int num)
	{
		int pali=0;
		int temp;
		int num1=num;
		while(num>0)
		{
			temp=num%10;
			num=num/10;
			pali=temp+pali*10;
		}
		if(pali==num1)
		{
			System.out.println("Palindrome Number");
		}
		else
		{
			System.out.println("Not Palindrome");
		}
	}
}
