package javaCollectionsPrograms;
import java.util.Map;
import java.util.TreeMap;
public class Iterate {
	public static void main(String[] args) {
		TreeMap<Integer, String> treeMap = new TreeMap<>();
		treeMap.put(3,"Three");
		treeMap.put(1,"One");
		treeMap.put(2," Two");
		for(Map.Entry<Integer, String> entry : treeMap.entrySet()) {
			Integer Key = entry.getKey();
			String value =entry.getValue();
			System.out.println("Key: " + Key + ", Value: " + value);
		}
	}
}