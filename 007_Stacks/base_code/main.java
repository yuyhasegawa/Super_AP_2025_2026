import pkg.*;
import java.util.Scanner;
import java.util.HashMap;
import java.time.*;
import java.lang.*;

public class main 
{
	public static void main(String args[]) 
	{
		HashMap<String, int> priority = new HashMap<>();
		priority.put("(", 0);
		priority.put(")", 0);
		priority.put("*", 1);
		priority.put("/", 1);
		priority.put("%", 1);
		priority.put("+", 2);
		priority.put("-", 2);
		String postfixNotation = "";
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter infix notation: ");
		String infixNotation = sc.nextLine();
		
		for(int i = 0; i < infixNotation.length(); i++)
		{
			
		}
	}
}
