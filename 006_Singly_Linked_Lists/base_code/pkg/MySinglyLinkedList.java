package pkg;
import java.util.Scanner;
import java.util.Random;


public class MySinglyLinkedList {
	Node head;

	/* 
		Postcondition: The head will be null 
	*/
	public MySinglyLinkedList() {
		head = null;
	}

	/* 
		Receives an integer position, searches through the SinglyLinkedList for the position and returns the data at that positon
	   	If the position doesn't exist, it returns -1
	*/
	
	public int get(int pos){
		if(head == null)
			return -1;
		Node el = head;
		for(int i = 0; i < pos; i++)
		{
			if(el.getNext() == null)
				return -1;
			el = el.getNext();
		}
		
		return el.getData();
	}

	/*
		Insert a new Node at the given position with the data given
	*/
	public void insert(int pos, int data) {
		if(head == null)
		{
			head = new Node(data);
			return;
		}
		
		if(pos == 0)
		{
			Node newHead = new Node(data);
			newHead.setNext(head);
			head = newHead;
			return;
		}
		
		Node el = head;
		for(int i = 1; i < pos; i++)
		{
			if(el.getNext() == null)
			{
				el.setNext(new Node(data));
				return;
			}
			el = el.getNext();
		}
		
		if(el.getNext() == null)
		{
			el.setNext(new Node(data));
			return;
		}
		
		Node currentPos = el.getNext();
		el.setNext(new Node(data));
		el = el.getNext();
		el.setNext(currentPos);
	}

	/*
		Remove the node at the given position
		If no position exists, don't change the list
	*/
	
	public void remove(int pos){
		if(head == null)
			return;
		
		if(pos == 0)
		{
			if(head.getNext() == null)
				return;
			head = head.getNext();
			return;
		}

		Node el = head;
		Node next;
		for(int i = 1; i < pos; i++)
		{
			if(el.getNext() == null)
				return;
			el = el.getNext();
		}

		if(el.getNext() == null)
		{
			el = null;
			return;
		}

		next = el.getNext().getNext();
		el.setNext(next);
	}

	/*
		Print all data values in the LinkedList 
	*/
	public void printList(){
		if(head == null)
			return;
		Node el = head;
		do
		{
			System.out.print(el.getData() + " ");
			el = el.getNext();
		} while(el != null);
		
		System.out.println();
		
	}
}
