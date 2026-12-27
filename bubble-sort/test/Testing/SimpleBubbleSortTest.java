package Testing;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class SimpleBubbleSortTest {

    private static int passed = 0;

    // Use an assertion that is always active, even without the -ea JVM flag.
    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    // Verify the actual comparison and swap counts printed by sort().
    private static void checkStats(String name, String output,
                                   long comparisons, long swaps) {
        String expected = "Comparisons: " + comparisons + ", Swaps: " + swaps;

        assertTrue(expected.equals(output.trim()),
                   name + ": expected " + expected + ", got " + output.trim());
    }

    // Test the integer method independently and check both the result and counts.
    private static void verifyArray(String name, int[] input, boolean ascending,
                                    int[] expected, long comparisons, long swaps) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;

        // Capture the counts printed by the production method.
        try (PrintStream captured = new PrintStream(output)) {
            System.setOut(captured);
            SimpleBubbleSort.sort(input, ascending);
        } finally {
            System.setOut(original);
        }

        assertTrue(Arrays.equals(expected, input),
                   name + ": expected " + Arrays.toString(expected)
                   + ", got " + Arrays.toString(input));

        checkStats(name, output.toString(), comparisons, swaps);
        passed++;
        System.out.println("PASS: " + name);
    }

    // Check the order of the actual TestCase objects, not just their durations.
    private static void verifyList(String name,
                                   List<SimpleBubbleSort.TestCase> input,
                                   boolean ascending,
                                   List<SimpleBubbleSort.TestCase> expected,
                                   long comparisons, long swaps) {
        Comparator<SimpleBubbleSort.TestCase> byDuration =
            Comparator.comparingInt(SimpleBubbleSort.TestCase::getDuration);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;

        try (PrintStream captured = new PrintStream(output)) {
            System.setOut(captured);
            SimpleBubbleSort.sort(input, byDuration, ascending);
        } finally {
            System.setOut(original);
        }

        // TestCase does not override equals(), so list equality checks the original
        // object references in the expected order. This also verifies stability.
        assertTrue(Objects.equals(expected, input),
                   name + ": expected " + expected + ", got " + input);

        checkStats(name, output.toString(), comparisons, swaps);
        passed++;
        System.out.println("PASS: " + name);
    }

    public static void main(String[] args) {

        // Standard ascending and descending sorting.
        verifyArray("Ascending", new int[]{5, 3, 9, 1, 7}, true,
                    new int[]{1, 3, 5, 7, 9}, 10, 5);

        verifyArray("Descending", new int[]{5, 3, 9, 1, 7}, false,
                    new int[]{9, 7, 5, 3, 1}, 10, 5);

        // Rule 3: empty array.
        verifyArray("Empty array", new int[]{}, true, new int[]{}, 0, 0);

        // Rule 3: single element.
        verifyArray("One element", new int[]{7}, true, new int[]{7}, 0, 0);

        // Rule 3: duplicate numbers, in both directions.
        verifyArray("Duplicates ascending", new int[]{3, 1, 3, 2, 1}, true,
                    new int[]{1, 1, 2, 3, 3}, 10, 6);

        verifyArray("Duplicates descending", new int[]{3, 1, 3, 2, 1}, false,
                    new int[]{3, 3, 2, 1, 1}, 7, 2);

        // Rule 3: negative numbers, in both directions.
        verifyArray("Negative numbers ascending", new int[]{-2, 5, -8, 0}, true,
                    new int[]{-8, -2, 0, 5}, 6, 3);

        verifyArray("Negative numbers descending", new int[]{-2, 5, -8, 0}, false,
                    new int[]{5, 0, -2, -8}, 6, 3);

        // Rule 3: already sorted. Check early exit using the exact counts.
        verifyArray("Already sorted ascending", new int[]{1, 2, 3, 4, 5}, true,
                    new int[]{1, 2, 3, 4, 5}, 4, 0);

        verifyArray("Already sorted descending", new int[]{5, 4, 3, 2, 1}, false,
                    new int[]{5, 4, 3, 2, 1}, 4, 0);

        // Rule 3: reverse sorted. Check the worst-case comparison and swap counts.
        verifyArray("Reverse sorted for ascending", new int[]{5, 4, 3, 2, 1}, true,
                    new int[]{1, 2, 3, 4, 5}, 10, 10);

        verifyArray("Reverse sorted for descending", new int[]{1, 2, 3, 4, 5}, false,
                    new int[]{5, 4, 3, 2, 1}, 10, 10);

        // Additional robustness check.
        verifyArray("Null array", null, true, null, 0, 0);

        verifyArray("All equal integers", new int[]{4, 4, 4, 4}, true,
                    new int[]{4, 4, 4, 4}, 3, 0);

        // Object sorting: keep the original objects so their identity and order
        // can be checked. Login and Logout have equal durations of 5 seconds.
        SimpleBubbleSort.TestCase login = new SimpleBubbleSort.TestCase("Login", 5);
        SimpleBubbleSort.TestCase payment = new SimpleBubbleSort.TestCase("Payment", 2);
        SimpleBubbleSort.TestCase logout = new SimpleBubbleSort.TestCase("Logout", 5);
        SimpleBubbleSort.TestCase search = new SimpleBubbleSort.TestCase("Search", 3);

        // Use a fresh list for each direction to keep both tests independent.
        verifyList("Objects ascending and stable",
                   Arrays.asList(login, payment, logout, search), true,
                   Arrays.asList(payment, search, login, logout), 6, 3);

        verifyList("Objects descending and stable",
                   Arrays.asList(login, payment, logout, search), false,
                   Arrays.asList(login, logout, search, payment), 5, 2);

        // Already sorted object list should also stop after one pass.
        verifyList("Already sorted objects",
                   Arrays.asList(payment, search, login, logout), true,
                   Arrays.asList(payment, search, login, logout), 3, 0);

        // Equal duration objects must keep their original order.
        verifyList("Equal durations", Arrays.asList(logout, login), true,
                   Arrays.asList(logout, login), 1, 0);

        // Extra checks for empty, single-element and null object lists.
        verifyList("Empty object list", Arrays.asList(), true,
                   Arrays.asList(), 0, 0);

        verifyList("Single object", Arrays.asList(login), true,
                   Arrays.asList(login), 0, 0);

        verifyList("Null object list", null, true, null, 0, 0);

        System.out.println("\nAll " + passed + " unit tests passed.");
    }
}
