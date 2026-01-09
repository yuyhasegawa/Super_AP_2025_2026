import pkg.*;
import java.util.*;
import java.time.*;
import java.lang.*;
import java.io.*;

class main {
	
	public static void main(String args[]) 
	{
		ArrayList<DayBirth> arr = new ArrayList<DayBirth>();
		ArrayList<DayBirth> male = new ArrayList<DayBirth>();
		ArrayList<DayBirth> female = new ArrayList<DayBirth>();
		try(BufferedReader br = new BufferedReader(new FileReader("births.csv"))) 
		{
			int i = 0;
			String line;
			while((line = br.readLine()) != null)
			{
				String[] elements = line.split(",");
				if(i != 0)
				{
					try 
					{
						int year = Integer.parseInt(elements[0]);
						int month = Integer.parseInt(elements[1]);
						int day;
						if(elements[2].equals("null"))
							day = -1;
						else
							day = Integer.parseInt(elements[2]);
						int births = Integer.parseInt(elements[4]);
						arr.add(new DayBirth(year, month, day, elements[3], births));
						
						if(elements[3].equals("F"))
							female.add(new DayBirth(year, month, day, elements[3], births));
						else
							male.add(new DayBirth(year, month, day, elements[3], births));
							
					} catch(NumberFormatException e) 
					{
						System.out.println(e.getMessage());
					}
				}
				i++;
			}
		} catch(IOException e)
		{
			System.out.println(e.getMessage());
		}

		mergeSort(arr, 0, arr.size()-1);
		mergeSort(male, 0, male.size()-1);
		mergeSort(female, 0, female.size()-1);
		
		writeFile("SortBirthMergeSort.csv", arr);
		writeFile("SortBirthMaleMergeSort.csv", male);
		writeFile("SortBirthFemaleMergeSort.csv", female);
	}
	
	public static void merge(ArrayList<DayBirth> arr, int first, int mid, int last)
	{
		ArrayList<DayBirth> arr1 = new ArrayList<DayBirth>();
		ArrayList<DayBirth> arr2 = new ArrayList<DayBirth>();

		int arr1Size = mid - first + 1;
		int arr2Size = last - mid;
		
		for(int i = 0; i < arr1Size; i++)
			arr1.add(arr.get(first+i));
			
		for(int i = 0; i < arr2Size; i++)
			arr2.add(arr.get(mid + i + 1));
		
		int arr1Index = 0, arr2Index = 0, arrIndex = first;
			
		while(arr1Index < arr1.size() && arr2Index < arr2.size())
		{
			if(arr1.get(arr1Index).getBirths() <= arr2.get(arr2Index).getBirths())
			{
				arr.set(arrIndex, arr1.get(arr1Index));
				arr1Index++;
			}
			
			else if(arr2.get(arr2Index).getBirths() < arr1.get(arr1Index).getBirths())
			{
				arr.set(arrIndex, arr2.get(arr2Index));
				arr2Index++;
			}
			arrIndex++;
		}
		
		while(arr1Index < arr1.size())
		{
			arr.set(arrIndex, arr1.get(arr1Index));
			arrIndex++;
			arr1Index++;
		}
		
		while(arr2Index < arr2.size())
		{
			arr.set(arrIndex, arr2.get(arr2Index));
			arrIndex++;
			arr2Index++;
		}
	}
	
	public static void mergeSort(ArrayList<DayBirth> arr, int first, int last)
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
	public static void writeFile(String fileName, ArrayList<DayBirth> arr)
	{
		try(FileWriter wr = new FileWriter(fileName))
		{
			wr.write("year,month,day,gender,births\n");
			for(var el : arr)
				wr.write(el + "\n");
		} catch(IOException e)
		{
			System.out.println(e.getMessage());
		}
	}
}