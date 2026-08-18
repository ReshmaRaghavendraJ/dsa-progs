package Practisepgms;

import java.util.ArrayList;
import java.util.Collections;

public class ReverseArray {

	public static void main(String[] args) 
	{
		ArrayList<Integer> arr1=new ArrayList<>();
		arr1.add(1);
		arr1.add(2);
		arr1.add(3);
		arr1.add(4);
		arr1.add(5);
		Collections.reverse(arr1);
		System.out.print(arr1);
	}
}
