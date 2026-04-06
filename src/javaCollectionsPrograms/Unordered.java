package javaCollectionsPrograms;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
public class Unordered {
	public static void main(String[] args) {
		Set<Integer> hashSetNumbers = new HashSet<>();
		hashSetNumbers.add(10);
		hashSetNumbers.add(20);
		hashSetNumbers.add(30);
		hashSetNumbers.add(40);
		hashSetNumbers.add(50);
		System.out.println("Original HashSet: " + hashSetNumbers);
		List<Integer> arrayListNumbers = new ArrayList<>(hashSetNumbers);
		System.out.println("Converted ArrayList: " + arrayListNumbers);
	}	
	}