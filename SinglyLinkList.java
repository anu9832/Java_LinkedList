package com.java.TrainingDay3.LinkedList;

public class SinglyLinkList {
	
	private Node Head; // This is the head node pointer which will points to the first node.
	
	public void InsertAtBeginning(int Data) {
		Node NewNode = new Node(Data);      // Allocate memory for new node
		NewNode.next = Head;               // Assign the address of head tn the next of new node
		Head = NewNode;                   // point the head node pointer to new node
	}
	
	// Function to insert new node at the end of the linked list
	
	public void InsertAtEnd(int Data) {
		Node NewNode = new Node(Data);      // Allocate Mempory for new node
		if(Head == null) {                 // Check whether the linked list is empty or nor 
			Head = NewNode;               // If empty, point head node pointer to new node
			return;                       // exit the function
		}
		
		// If the linked is not empty
		
		Node DummyNode = Head;             
		while(DummyNode.next != null) {
			DummyNode = DummyNode.next;
		}
		
		// Once DummyNode reached to end
		DummyNode.next = NewNode;
	}
	
	public void DisplayList() {
		if(Head == null) {           // check whether head is null or not
			System .out.println("Linked List Empty.");
			return;
		}
		
		// If list is not empty
		Node DummyNode = Head;
		while(DummyNode != null) {
			System.out.print(DummyNode.data +"-->");
			DummyNode = DummyNode.next;
		}
		System.out.println("NULL");
	}
	
	// Function to search any value in linked list
	public boolean Search(int Data) {
		if(Head == null) {
			System.out.println("Linked list empty");
			return false;
		}
		Node DummyNode = Head;
		while(DummyNode != null) {
			if(DummyNode.data == Data) {
				return true;
			}
			DummyNode = DummyNode.next;
		}
		return false;
	}
	//Function to insert Node at any position
	public void InsertAtPosition(int Position, int Data) {
		if(Head == null) {
			System.out.println("Linked list Empty");
			return;
		}
		if(Position < 1) {
			System.out.println("Position Must be greater than equals 1");
			return;
		}
		Node NewNode = new Node(Data);
		if(Position == 1) {
			NewNode.next = Head;
			Head = NewNode;
			return;
		}
		Node DummyNode = Head;
		for(int i=1; i<Position-1 && DummyNode != null; ++i) {
			DummyNode = DummyNode.next;
		}
		if(DummyNode == null) {
			System.out.println("Position out of range");
			return;
		}
		NewNode.next = DummyNode.next;
	}
     // Function the delete node by position
	public void DeleteAtPosition(int Position) {
		if(Head == null) {
			System.out.println("Linked list empty");
			return;
		}
		if(Position < 1) {
			System.out.println("Podition Must be Greater than equal 1");
			return;
		}
		if(Position == 1) {
			Head = Head.next;
			return;
		}
		Node DummyNode = Head;
		for(int i=1; i<Position-1 && DummyNode != null; i++) {
			DummyNode = DummyNode.next;
		}
		if(DummyNode == null || DummyNode.next == null) {
			System.out.println("Pos Out of Range");
			return;
		}
		DummyNode.next = DummyNode.next.next;
	}
	public void DeleteByValue(int val) {
		if(Head == null) {
			System.out.println("Empty linked list");
			return;
		}
		if(Head.data == val) {
			Head = Head.next;
			return;
		}
		Node DummyNode = Head;
		while(DummyNode.next != null && DummyNode.next.data != val) {
			DummyNode = DummyNode.next;
		}
		if(DummyNode == null || DummyNode.next == null ) {
			System.out.println("Value not found");
			return;
		}
		DummyNode.next=DummyNode.next.next;
	
	}
}
