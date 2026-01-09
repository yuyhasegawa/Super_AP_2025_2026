package pkg;
import java.util.Scanner;
import java.util.Random;


public class Stack {
	/*  LAST IN FIRST OUT  */
	Node top;

	/* 
		Postcondition: The top will be null.
	*/
	public Stack() 
	{
		top = null;
	}

	/*
		Insert a new Node on top of the stack
	*/
	public void push(String data)
	{
		if(top == null)
			top = new Node(data);
		else
		{
			Node a = new Node(data);
			a.setNext(top);
			top = a;
		}
	}

	/*
		Removes the top node of the stack
	*/
	public String pop()
	{
		if(top == null)
			return null;
		String data = top.getData();
		Node a = top.getNext();
		top = a;
		return data;
	}

	/*
		Returns the top value of the stack. Doesn't pop. 
	*/
	public String peek()
	{
		if(top == null)
			return null;
		return top.getData();
	}

	/*
		Checks if the stack is empty. 
	*/
	public boolean isEmpty()
	{
		return top == null;
	}
}
