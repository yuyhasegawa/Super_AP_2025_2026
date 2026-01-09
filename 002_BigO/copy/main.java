import pkg.*;
import java.util.*;
import java.time.*;
import java.lang.*;


class main {
	public static void main(String args[]) {
		int [] times = {10000000};
		int [] nums = new int[100];
		Stopwatch s = new Stopwatch();

		System.out.println("-------------------Test-------------------");
		System.out.println("");
		for(int i : times){
			System.out.println("Interval: " + i);
			nums = new int[i];
			randomize(nums);
			s.start();	
			//  Put your method between these two comments
			selectionSort(nums);
			//
			s.stop();
			System.out.println("Duration: " + Stopwatch.readable(s.read()));
			System.out.println("");
		}
	}
	
	public static void randomize(int[] array)
	{
		for(int i = 0; i < array.length; i++)
			array[i] = (int)(Math.random() * 200001);
	}
	
	public static boolean search(int[] array)
	{
		int num = (int)(Math.random() * 200001);
		for(int el : array)
			if(el == num)
				return true;
		return false;
	}
	
	public static void bubbleSort(int[] array)
	{
		int flag = 0;
		for(int i = 0; i < array.length - 1; i++)
		{
			for(int j = 0; j < array.length - i -1; j++)
				if(array[j] > array[j+1])
				{
					int temp = array[j];
					array[j] = array[j+1];
					array[j+1] = temp;
					flag = 1;
				}
			if(flag == 0)
				return;
			flag = 0;
		}
	}
	
	public static void insertionSort(int[] array)
	{
		int i, j, a;
		for(i = 1; i < array.length; i++)
		{
			j = i-1;
			a = array[i];
			while(j >= 0 && array[j] > a)
			{
				array[j+1] = array[j];
				j--;
			}
			array[j+1] = a;
		}
	}
	
	public static void selectionSort(int[] array)
	{
		int min = 0, j = 0;
		for(int i = 0; i < array.length-1; i++)
		{
			for(j = i+1; j < array.length; j++)
				if(array[min] > array[j])
					min = j;
			int temp = array[i];
			array[i] = array[min];
			array[min] = temp;
		}
	}
}

