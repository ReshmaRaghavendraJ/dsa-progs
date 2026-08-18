package Practisepgms;

public class Palindromestring {

	public static void main(String[] args)
	{
		String name="madan";
		Palindromestring p=new Palindromestring();
		int len=name.length()-1;
		int start=0;
		int end=len;
		boolean result=p.Palindrome(name,start,end);
		if(result)
		{
			System.out.println("String is Palindrome");
		}
		else
		{
			System.out.println("String is not a Palindrome");
		}
	}
	public static boolean Palindrome(String name,int start,int end)
	{
			if(start>=end)
			{
				return true;
			}
			else
			{
				char startchar=name.charAt(start);
				char endchar=name.charAt(end);
				end--;
				start++;
				if(startchar!=endchar)
				{
					return false;
				}
			}
			return Palindrome(name,start,end);
	}
}
