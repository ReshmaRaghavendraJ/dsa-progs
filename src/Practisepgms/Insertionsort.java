package Practisepgms;

public class Insertionsort {

	public static void main(String[] args)
	{
		int nums[]= {7,4,1,5,3};
		Insertionsort i=new Insertionsort();
		i.Insertionsorting(nums);
	}
	public static void Insertionsorting(int nums[])
	{
		for(int i=1;i<=nums.length-1;i++)
		{
			int key;
			key=nums[i];
			int j=i-1;
			while(j>=0 && nums[j]>key)
			{
				nums[j+1]=nums[j];
				j--;
			}
			nums[j+1]=key;	
		}
		for(int i=0;i<=nums.length-1;i++)
		{
			System.out.print(nums[i]+" ");
		}
	}

}
