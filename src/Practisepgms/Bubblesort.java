package Practisepgms;

public class Bubblesort {

	public static void main(String[] args) 
	{
		int arr[]= {5,4,3,2,1};
		int n=arr.length;
		Bubblesort b=new Bubblesort();
		b.Bubblesorting(n, arr);
	}
	public static void Bubblesorting(int n,int arr[])
	{
		int temp;
		for(int i=n-1;i>=0;i--)
		{
			boolean swapped=false;
			for(int j=0;j<=i-1;j++)
			{
				if(arr[j]>arr[j+1])
				{
					temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
					swapped=true;
				}
			}	
			if(swapped==false)
			{
				break;
			}
		}
		for(int i=0;i<n;i++)
		{
		System.out.print(arr[i]+" ");
		}
	}
}
