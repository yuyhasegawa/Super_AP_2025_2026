import pkg.*;
import java.util.*;
import java.time.*;
import java.lang.*;
import java.io.*;

class main 
{

	public static void main(String args[]) 
	{
		ArrayList<DayBirth> arr = new ArrayList<DayBirth>();
		ArrayList<DayBirth> male = new ArrayList<DayBirth>();
		ArrayList<DayBirth> female = new ArrayList<DayBirth>();
		
		try(BufferedReader br = new BufferedReader(new FileReader("births.csv")))
		{
			String line;
			int i = 0;
			while((line = br.readLine()) != null)
			{
				if(i != 0)
				{
					String[] elements = line.split(",");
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
						
						if(elements[3].equals("F"))
							female.add(new DayBirth(year, month, day, elements[3], births));
						else
							male.add(new DayBirth(year, month, day, elements[3], births));
						arr.add(new DayBirth(year, month, day, elements[3], births));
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
		
		quickSort(arr, 0, arr.size()-1);
		quickSort(male, 0, male.size()-1);
		quickSort(female, 0, female.size()-1);
		
		writeFile("SortBirthsQuickSort.csv", arr);
		writeFile("SortBirthsMaleQuickSort.csv", male);
		writeFile("SortBirthsFemaleQuickSort.csv", female);
	}
	
	public static void quickSort(ArrayList<DayBirth> arr, int low, int high)
	{
		if(low < high)
		{
			int pivot = partition(arr, low, high);
			quickSort(arr, low, pivot-1);
			quickSort(arr, pivot + 1, high);
		}
	}
	
	public static int partition(ArrayList<DayBirth>arr, int low, int high)
	{
		DayBirth pivot = arr.get(high);
		int i = (low - 1);
		for(int j = low; j < high; j++)
		{
			if(arr.get(j).getBirths() < pivot.getBirths())
			{
				i++;
				DayBirth temp = arr.get(i);
				arr.set(i, arr.get(j));
				arr.set(j, temp);
			}
		}
		DayBirth temp = arr.get(i+1);
		arr.set(i+1, arr.get(high));
		arr.set(high, temp);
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
