import pkg.*;
import java.util.*;
import java.time.*;
import java.lang.*;


class main {
	public static void main(String args[]) {
		int [] times = {10, 100, 1000, 10000, 100000, 1000000, 10000000};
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
			quickSort(nums, 0, nums.length - 1);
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
	public static void merge(int[] arr, int first, int mid, int last)
	{
		int[] arr1 = new int[mid - first + 1];
		int[] arr2 = new int[last - mid];
		
		for(int i = 0; i < arr1.length; i++)
			arr1[i] = arr[first + i];
			
		for(int i = 0; i < arr2.length; i++)
			arr2[i] = arr[mid + i + 1];
		
		int arr1Index = 0, arr2Index = 0, arrIndex = first;
			
		while(arr1Index < arr1.length && arr2Index < arr2.length)
		{
			if(arr1[arr1Index] <= arr2[arr2Index])
			{
				arr[arrIndex] = arr1[arr1Index];
				arr1Index++;
			}
			
			else if(arr2[arr2Index] < arr1[arr1Index])
			{
				arr[arrIndex] = arr2[arr2Index];
				arr2Index++;
			}
			
			arrIndex++;
		}
		
		while(arr1Index < arr1.length)
		{
			arr[arrIndex] = arr1[arr1Index];
			arrIndex++;
			arr1Index++;
		}
		
		while(arr2Index < arr2.length)
		{
			arr[arrIndex] = arr2[arr2Index];
			arrIndex++;
			arr2Index++;
		}
	}
	
	public static void mergeSort(int[] arr, int first, int last)
	{
		if(last > first)
		{
			int mid = (first + last)/2;
			
			mergeSort(arr, first, mid);
			mergeSort(arr, mid+1, last);
			
			merge(arr, first, mid, last);
		}
	}
		public static void quickSort(int[] arr, int low, int high)
	{
		if(low < high)
		{
			int pivot = partition(arr, low, high);
			quickSort(arr, low, pivot-1);
			quickSort(arr, pivot + 1, high);
		}
	}
	
	public static int partition(int[] arr, int low, int high)
	{
		int pivot = arr[high];
		int i = (low - 1);
		for(int j = low; j < high; j++)
		{
			if(arr[j] < pivot)
			{
				i++;
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
			}
		}
		int temp = arr[i+1];
		arr[i+1] = arr[high];
		arr[high] = temp;
		return i+1;
	}
}

