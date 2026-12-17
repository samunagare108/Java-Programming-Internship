import java.util.Arrays;

public class SortingSearching {

    public static void main(String[] args) {

        int[] numbers = {50, 20, 40, 10, 30};

        // Sorting
        Arrays.sort(numbers);

        System.out.println("Sorted Numbers: " +
                           Arrays.toString(numbers));

        // Binary Search
        int key = 30;

        int result = Arrays.binarySearch(numbers, key);

        if (result >= 0) {
            System.out.println(key + " found at index " + result);
        } else {
            System.out.println(key + " not found");
        }
    }
}