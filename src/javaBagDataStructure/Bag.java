package javaBagDataStructure;

import java.util.HashMap;
import java.util.Map;

// Bag with generic type T,
public class Bag<T> {
	private Map<T, Integer> map;
	
	// Public constructor
	public Bag() {
		map = new HashMap<>();
	}
	
	// Adds an item to the bag
	public void add(T item) {
		map.put(item,  map.getOrDefault(item, 0) + 1);
	}
	
	// Removes one occurrence of an item from the bag
	public void remove(T item) {
		if (map.containsKey(item)) {
			int count = map.get(item);
			if (count > 1) {
				map.put(item, count - 1);
			} else {
				map.remove(item);
			}
		}
	}
	
	// Returns true/false if an item is in the bag
	public boolean contains(T item) {
		return map.containsKey(item);
	}
	
	public int count(T item) {
		return map.getOrDefault(item, 0);
	}
	
	// Prints all items in the bag along with their counts
    public void print() {
        if (map.isEmpty()) {
            System.out.println("The basket is empty.");
        } else {
            System.out.println("Items in the basket:");
            for (Map.Entry<T, Integer> entry : map.entrySet()) {
                System.out.println(entry.getKey() + ": " + entry.getValue());
            }
        }
    }
	
}
