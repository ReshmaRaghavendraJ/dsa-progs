package Practisepgms;

public class Characterhash {

	public static void main(String[] args) 
	{
		String s="abcdabefc";
		int n=s.length();;
		char q[]= {'a','c','z'};
		int count=0;
		for(int j=0;j<q.length;j++)
		{
		for(int i=0;i<n;i++)
		{
			if(q[j]==s.charAt(i))
			{
				count++;
			}
		}
		System.out.println(q[j] +": "+count);
		count=0;
		}
	}
}
