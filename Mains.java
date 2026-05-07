package com.java.TrainingDay3.LinkedList;

public class Mains {
	
	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		SinglyLinkList List = new SinglyLinkList();
		List.InsertAtEnd(20);
		List.InsertAtEnd(30);
		List.InsertAtBeginning(40);
		List.DisplayList();
		List.InsertAtPosition(4, 400);
		List.DisplayList();
		List.DeleteAtPosition(5);
		List.DeleteByValue(30);
		List.DisplayList();
		List.DisplayList();
	    System.out.println(List.Search(20));
		}

}
