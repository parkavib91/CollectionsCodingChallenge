package javaCollectionsPrograms;
import java.util.*;

public class Keys {
	public static void main(String[] args) {
		HashMap<String, Integer> unsortedMap = new HashMap<>();
		unsortedMap.put("John",21);
		unsortedMap.put("Maria",34);
		unsortedMap.put("Mark", 31);
		unsortedMap.put("Sydney",24);
		System.out.println("Unsorted Map: "+ unsortedMap);
		Map<String, Integer> sortedMap = new TreeMap<>(unsortedMap);
		System.out.println("Sorted Map by keys: " + sortedMap);
	}
}
