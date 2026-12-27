package Testing;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SimpleBubbleSort {

    // Sort an integer array in ascending or descending order.
    public static void sort(int[] arr, boolean ascending) {

        // Keep track of comparisons and swaps for each run.
        long comparisons = 0;
        long swaps = 0;

        // No sorting is needed for null, empty or single-element arrays.
        if (arr == null || arr.length < 2) {
            printStats(comparisons, swaps);
            return;
        }

        // After each pass, one more element reaches its correct position.
        for (int i = 0; i < arr.length - 1; i++) {

            boolean swapped = false;

            // Compare adjacent elements and skip already sorted elements.
            for (int j = 0; j < arr.length - 1 - i; j++) {

                comparisons++;

                // Ascending: swap if the left element is greater.
                // Descending: swap if the left element is smaller.
                // Equal elements are not swapped to maintain stability.
                if ((ascending && arr[j] > arr[j + 1]) ||
                    (!ascending && arr[j] < arr[j + 1])) {

                    // Swap both elements using a temporary variable.
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    swaps++;
                    swapped = true;
                }
            }

            // If no swapping happened, the array is already sorted.
            if (!swapped) {
                break;
            }
        }

        printStats(comparisons, swaps);
    }


    // Generic method to sort a list of objects.
    // T represents any object type, such as TestCase or Employee.
    // Comparator decides which property should be compared.
    public static <T> void sort(List<T> list,
                                Comparator<T> comparator,
                                boolean ascending) {

        long comparisons = 0;
        long swaps = 0;

        // No sorting is needed for null, empty or single-element lists.
        if (list == null || list.size() < 2) {
            printStats(comparisons, swaps);
            return;
        }

        for (int i = 0; i < list.size() - 1; i++) {

            boolean swapped = false;

            for (int j = 0; j < list.size() - 1 - i; j++) {

                // Retrieve two adjacent objects from the list.
                T left = list.get(j);
                T right = list.get(j + 1);

                comparisons++;

                // Compare objects using the provided Comparator.
                // Positive: left comes after right in comparator order.
                // Negative: left comes before right in comparator order.
                // Zero: both objects have equal sort values.
                int result = comparator.compare(left, right);

                // Swap based on the requested sorting direction.
                // Do not swap when the result is zero.
                if ((ascending && result > 0) ||
                    (!ascending && result < 0)) {

                    // Replace objects at their respective positions.
                    list.set(j, right);
                    list.set(j + 1, left);

                    swaps++;
                    swapped = true;
                }
            }

            // Stop early if no objects were swapped during this pass.
            if (!swapped) {
                break;
            }
        }

        printStats(comparisons, swaps);
    }


    // Print the total number of comparisons and swaps.
    private static void printStats(long comparisons, long swaps) {

        System.out.println("Comparisons: " + comparisons +
                           ", Swaps: " + swaps);
    }


    // TestCase class to demonstrate object sorting.
    static class TestCase {

        String name;
        int duration;

        // Initialize the test case name and duration in seconds.
        TestCase(String name, int duration) {
            this.name = name;
            this.duration = duration;
        }

        // Return the duration used by the Comparator.
        public int getDuration() {
            return duration;
        }

        // Display each test case in a readable format.
        @Override
        public String toString() {
            return name + "(" + duration + "s)";
        }
    }


    // Reusable method to execute different integer sorting scenarios.
    // This avoids repeating the same print statements in main.
    private static void demo(String name,
                             int[] arr,
                             boolean ascending) {

        System.out.println(name);

        sort(arr, ascending);

        System.out.println("Result: " + Arrays.toString(arr));
        System.out.println();
    }


    public static void main(String[] args) {

        // Scenario 1: Verify ascending sorting.
        // Expected: [1, 3, 5, 7, 9]
        demo("Ascending",
             new int[]{5, 3, 9, 1, 7}, true);


        // Scenario 2: Verify descending sorting.
        // Expected: [9, 7, 5, 3, 1]
        demo("Descending",
             new int[]{5, 3, 9, 1, 7}, false);


        // Scenario 3: Verify empty array handling.
        // Expected: Empty array, 0 comparisons and 0 swaps.
        demo("Empty array",
             new int[]{}, true);


        // Scenario 4: Verify single-element array handling.
        // Expected: [7], 0 comparisons and 0 swaps.
        demo("One element",
             new int[]{7}, true);


        // Scenario 5: Verify sorting with duplicate values.
        // Expected: [1, 1, 2, 3, 3]
        demo("Duplicates",
             new int[]{3, 1, 3, 2, 1}, true);


        // Scenario 6: Verify sorting with negative numbers.
        // Expected: [-8, -2, 0, 5]
        demo("Negative numbers",
             new int[]{-2, 5, -8, 0}, true);


        // Scenario 7: Verify early termination for an already sorted array.
        // Expected: 4 comparisons and 0 swaps.
        demo("Already sorted",
             new int[]{1, 2, 3, 4, 5}, true);


        // Scenario 8: Verify reverse-sorted array.
        // This represents the worst case for ascending Bubble Sort.
        // Expected: 10 comparisons and 10 swaps.
        demo("Reverse sorted",
             new int[]{5, 4, 3, 2, 1}, true);


        // Scenario 9: Verify null array handling.
        // Expected: No exception, 0 comparisons and 0 swaps.
        demo("Null array", null, true);


        // Create a list of test cases with their execution durations.
        // Login and Logout have the same duration to verify stability.
        List<TestCase> tests = Arrays.asList(
            new TestCase("Login", 5),
            new TestCase("Payment", 2),
            new TestCase("Logout", 5),
            new TestCase("Search", 3)
        );

        // Define the comparison rule based on execution duration.
        Comparator<TestCase> byDuration =
            Comparator.comparingInt(TestCase::getDuration);


        // Scenario 10: Sort test cases by duration in ascending order.
        // Login must remain before Logout because their durations are equal.
        // Expected: Payment(2s), Search(3s), Login(5s), Logout(5s)
        System.out.println("Test cases by duration (ascending)");

        sort(tests, byDuration, true);

        System.out.println("Result: " + tests);
        System.out.println();


        // Scenario 11: Sort test cases by duration in descending order.
        // Equal durations should still maintain their relative order.
        // Expected: Login(5s), Logout(5s), Search(3s), Payment(2s)
        System.out.println("Test cases by duration (descending)");

        sort(tests, byDuration, false);

        System.out.println("Result: " + tests);
    }
}
