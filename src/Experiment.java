import java.util.Arrays;
public class Experiment {

    private final Sorter   sorter   = new Sorter();
    private final Searcher searcher = new Searcher();

    private static final int SMALL  =    10;
    private static final int MEDIUM =   100;
    private static final int LARGE  =  1000;

    public long measureSortTime(int[] arr, String type) {
        int[] copy = Arrays.copyOf(arr, arr.length);

        long start = System.nanoTime();

        if (type.equalsIgnoreCase("basic")) {
            sorter.basicSort(copy);
        } else if (type.equalsIgnoreCase("advanced")) {
            sorter.advancedSort(copy);
        } else {
            System.out.println("Unknown sort type: " + type);
        }

        long end = System.nanoTime();
        return end - start;
    }

    public long measureSearchTime(int[] arr, int target) {
        long start = System.nanoTime();
        searcher.search(arr, target);
        long end   = System.nanoTime();
        return end - start;
    }
    public void runAllExperiments() {
        System.out.println("=".repeat(70));
        System.out.println("ALGORITHM PERFORMANCE EXPERIMENT");
        System.out.println("Algorithms: Bubble Sort | Quick Sort | Binary Search");
        System.out.println("=".repeat(70));

        int[] sizes = { SMALL, MEDIUM, LARGE };

        for (int size : sizes) {
            System.out.println("\n--- Array size: " + size + " elements ---");
            System.out.printf("%-20s %-20s %-20s%n", "Input type", "Bubble Sort (ns)", "Quick Sort (ns)");
            System.out.println("-".repeat(60));
            int[] random = sorter.generateRandomArray(size);
            long bubbleRandom = measureSortTime(random, "basic");
            long quickRandom  = measureSortTime(random, "advanced");
            System.out.printf("%-20s %-20d %-20d%n", "Random", bubbleRandom, quickRandom);

            int[] sorted = sorter.generateSortedArray(size);
            long bubbleSorted = measureSortTime(sorted, "basic");
            long quickSorted  = measureSortTime(sorted, "advanced");
            System.out.printf("%-20s %-20d %-20d%n", "Already sorted", bubbleSorted, quickSorted);

            int target = sorted[size / 2];
            long searchTime = measureSearchTime(sorted, target);
            System.out.printf("%nBinary Search for value %d in sorted array: %d ns%n", target, searchTime);
        }

        System.out.println("\n" + "=".repeat(70));
        System.out.println("  ANALYSIS SUMMARY");
        System.out.println("=".repeat(70));
        System.out.println("  Quick Sort is faster than Bubble Sort on large random arrays");
        System.out.println("  because its average complexity is O(n log n) vs O(n²).");
        System.out.println("  Bubble Sort wins on already-sorted arrays (O(n) with early exit).");
        System.out.println("  Binary Search is extremely fast: O(log n) steps regardless of size.");
        System.out.println("=".repeat(70));
    }
}