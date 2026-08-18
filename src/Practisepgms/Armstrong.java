package Practisepgms;

public class Armstrong {

	public static void main(String[] args) 
	{
		int num=153;
		Armstrong a=new Armstrong();
		if(a.Armstrongnumber(num))
		System.out.println("Armstrong Number");
		else
		System.out.println("Not an Armstrong Number");
	}
	public static boolean Armstrongnumber(int num)
	{
		int num1=num;
		int num2=num;
		int count=0;
		int finalres=0;
		int temp=0;
		while(num>0)
		{
			num=num/10;
			count++;
		}
		while(num1>0)
		{
			temp=num1%10;
			num1=num1/10;
			finalres=(int)Math.pow(temp,count)+finalres;
		}
		System.out.println("Total count= "+count);
		System.out.println(finalres);
		if(num2==finalres)
		{
			return true;
		}
		else
		{
			return false;
		}
	}
}
