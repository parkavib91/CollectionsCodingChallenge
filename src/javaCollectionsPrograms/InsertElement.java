package javaCollectionsPrograms;
import java.util.LinkedList;
public class InsertElement {
	   public static void main(String[] args) {
		   LinkedList <Integer> numberList = new LinkedList<>();
		   numberList.add(10);
		   numberList.add(20);
		   numberList.add(40);
		   numberList.add(50);
		   System.out.println("Original List:"+ numberList);
		   int indexToInsert = 2;
		   int elementToInsert = 30;
		   numberList.add(indexToInsert,elementToInsert);
		   System.out.println("List after inserting "+ elementToInsert + " at index " + indexToInsert + ": " + numberList); 
	   }
}