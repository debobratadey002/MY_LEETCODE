
import java.util.*;

class NumberContainers {

    HashMap<Integer, Integer> map;
    HashMap<Integer, TreeSet<Integer>> numbers;

    public NumberContainers() {
        map = new HashMap<>();
        numbers = new HashMap<>();
    }

    public void change(int index, int number) {

        // Check if index already contains a number
        if (map.containsKey(index)) {

            int oldNumber = map.get(index);

            // Remove index from old number's TreeSet
            numbers.get(oldNumber).remove(index);
        }

        // Update the index with the new number
        map.put(index, number);

        // Create TreeSet if number is not present
        numbers.putIfAbsent(number, new TreeSet<>());

        // Add index to the new number's TreeSet
        numbers.get(number).add(index);
    }

    public int find(int number) {

        // Check if number exists
        if (!numbers.containsKey(number) ||
            numbers.get(number).isEmpty()) {
            return -1;
        }

        // Return smallest index
        return numbers.get(number).first();
    }
}


/**
 * Your NumberContainers object will be instantiated and called as such:
 * NumberContainers obj = new NumberContainers();
 * obj.change(index,number);
 * int param_2 = obj.find(number);
 */