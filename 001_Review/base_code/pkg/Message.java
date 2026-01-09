package pkg;
import java.util.*;
import java.io.*;

public class Message {
	
	String auth;
	String subj;
	String bod;
	ArrayList<Message> messageList;
	int id;
	// Default Constructor
	public Message() {
		auth = "";
		subj = "";
		bod = "";
		messageList = new ArrayList<Message>();
		id = 0;
	}
	
	// Parameterized Constructor
	public Message(String auth, String subj, String bod, int i) {
		this.auth = auth;
		this.subj = subj;
		this.bod = bod;
		messageList = new ArrayList<Message>();
		this.id = i;
	}

	// This function is responsbile for printing the Message
	// (whether Topic or Reply), and all of the Message's "subtree" recursively:

	// After printing the Message with indentation n and appropriate format (see output details),
	// it will invoke itself recursively on all of the Replies inside its childList, 
	// incrementing the indentation value at each new level.

	// Note: Each indentation increment represents 2 spaces. e.g. if indentation ==  1, the reply should be indented 2 spaces, 
	// if it's 2, indent by 4 spaces, etc. 
	public void print(int indentation){
		if(indentation > 0)
			System.out.println();
		for(int i = 0; i < indentation; i++)
			System.out.print(" ");
		System.out.print("Message #" + id + ": ");
		System.out.println(subj);
		
		for(int i = 0; i < indentation; i++)
			System.out.print(" ");
		System.out.println("From " + auth + ": \"" + bod + "\"");
		
		for(int i = 0; i < messageList.size(); i++)
			messageList.get(i).print(indentation+2);
	}

	// Default function for inheritance
	public boolean isReply(){
		return true;
	}

	// Returns the subject String
	public String getSubject(){
		return subj;
	} 

	// Returns the ID
	public int getId(){
		return id;
	}

	// Adds a child pointer to the parent's childList.
	public void addChild(Message child){
		messageList.add(child);
	}

}
