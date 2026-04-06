package javaCollectionsPrograms;
import java .util.ArrayList;
public class ListEmpty {
	public static void main(String[] args) {
		ArrayList <Integer> numberList = new ArrayList<>();
		System.out.println("First check (List is Empty)");
		if(numberList.isEmpty()) {
			System.out.println("The ArrayList has no elements.");
		}else {
			System.out.println("The ArrayList has elements.");
		}
		numberList.add(75);
		numberList.add(35);
		numberList.add(20);
		
		System.out.println("\n Second check (List is not empty)");
		if(numberList.isEmpty()) {
			System.out.println("The ArrayList has no elements.");
		}else {
			System.out.println("The ArrayList has elements.");
		}
		System.out.println("\nContent of the ArrayList: " + numberList);
	}
}