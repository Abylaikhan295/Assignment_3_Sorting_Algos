public class Main {

    public static void main(String[] args) {

        Sorter   sorter   = new Sorter();
        Searcher searcher = new Searcher();
        Experiment experiment = new Experiment();

        System.out.println("=".repeat(50));
        System.out.println("  DEMO: Small array (10 elements)");
        System.out.println("=".repeat(50));

        int[] demo = sorter.generateRandomArray(10);
        System.out.print("Original:      ");
        sorter.printArray(demo);

        int[] bubbleDemo = java.util.Arrays.copyOf(demo, demo.length);
        sorter.basicSort(bubbleDemo);
        System.out.print("Bubble sorted: ");
        sorter.printArray(bubbleDemo);

        int[] quickDemo = java.util.Arrays.copyOf(demo, demo.length);
        sorter.advancedSort(quickDemo);
        System.out.print("Quick sorted:  ");
        sorter.printArray(quickDemo);

        int target = quickDemo[quickDemo.length / 2];
        int index  = searcher.search(quickDemo, target);
        System.out.println("Binary search for " + target + " → index " + index);

        System.out.println();
        experiment.runAllExperiments();
    }
}