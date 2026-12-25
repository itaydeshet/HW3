package il.ac.tau.cs.software1.collections;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;
import java.util.Collections;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		// Step 1: for every character, count in how many dictionaries it is mapped to
		// each string
		Map<Character, Map<String, Integer>> countsTable = new HashMap<>();
		for (Map<Character, Set<String>> currentMap : mapsList) {
			for (char c : currentMap.keySet()) {
				if (!countsTable.containsKey(c)) {
					countsTable.put(c, new HashMap<>());
				}
				Map<String, Integer> counts = countsTable.get(c);
				for (String s : currentMap.get(c)) {
					counts.put(s, counts.getOrDefault(s, 0) + 1);
				}
			}
		}

		// Step 2: for every character, take the largest count
		Map<Character, Integer> maxMap = new HashMap<>();
		for (char c : countsTable.keySet()) {
			int max = 0;
			for (int count : countsTable.get(c).values()) {
				if (count > max) {
					max = count;
				}
			}
			maxMap.put(c, max);
		}
		return maxMap;
	}
	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> clonedList = new ArrayList<>(lst);
		Comparator<Integer> weirdComparator = new Comparator<Integer>() {
			@Override
			public int compare(Integer a, Integer b){
				if (a%p == b%p){
					return 0;
				}
				if (ABeforeB(a, b, p)){
					return -1;
				}
				else{
					return 1;
				}
			}
		};
		Collections.sort(clonedList, weirdComparator);
		return clonedList;
	}
	
	private static boolean ABeforeB(int a, int b, int p){
		return Math.cos(((double)a) % p) < Math.cos(((double)b) % p);
	}
}
