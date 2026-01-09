import pkg.*;
import java.util.*;
import java.time.*;
import java.lang.*;

class main {
	public static void main(String args[]) {
		MySinglyLinkedList list = new MySinglyLinkedList();
		for(int i = 0; i < 20; i++)
			list.insert(i, (int)(Math.random() * 100));
		for(int i = 0; i < 20; i++)
			list.insert(i, -1);
		list.printList();
		for(int i = 0; i < 40; i++)
		{
			int data = list.get(39);
			list.remove(39);
			list.insert(i, data);
		}
		list.printList();
	}
}
