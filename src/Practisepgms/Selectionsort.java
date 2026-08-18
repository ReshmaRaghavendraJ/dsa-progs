package Practisepgms;

public class Selectionsort {

	public static void main(String[] args)
	{
		int arr[]= {13,46,24,52,20,9};
		int n=arr.length;
		Selectionsort s=new Selectionsort();
		s.Selection(n,arr);
	}
	public static void Selection(int n,int arr[])
	{
		int minindex;
		int temp;
		for(int i=0;i<n;i++)
		{
			minindex=i;
			for(int j=i+1;j<n;j++)
			{
			if(arr[j]<arr[minindex])
			{
				minindex=j;
			}
			}
			temp=arr[i];
			arr[i]=arr[minindex];
			arr[minindex]=temp;
			System.out.println(arr[i]);
	}
}
}
