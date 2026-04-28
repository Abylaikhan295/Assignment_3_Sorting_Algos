Assignment 3 – Sorting and Searching
Abylaikhan Zhumagul IT-2502

A.Project Overview:
Description of Selected Algorithms
This project implements and benchmarks three fundamental computer-science algorithms:
Bubble Sort, Quick Sort, and Binary Search. The experiment measures their execution times
across different input sizes and input states (random vs. already-sorted) to produce empirical
evidence that validates or challenges textbook complexity claims.
Purpose of the Experiment
The goal is to answer a practical question: how do theoretical time complexities translate to realworld nanosecond measurements on the JVM? By testing arrays of 10, 100, and 1,000
elements in both random and sorted configurations, the experiment reveals:
• How quickly Bubble Sort degrades on large, random data
• Where Quick Sort's worst case (already-sorted arrays) surfaces
• Why Binary Search remains blindingly fast regardless of array size

B. Algorithm Descriptions:
Bubble Sort (basicSort)
Bubble Sort repeatedly steps through the array, comparing adjacent elements and swapping
them when they are out of order. After each full pass, the largest unsorted element 'bubbles' to
its correct position at the end. An optimized flag (swapped) causes early termination if no swaps
occur in a pass, giving it O(n) performance on already-sorted data.
How It Works — Step by Step
• Outer loop runs up to n − 1 passes.
• Inner loop compares arr[j] and arr[j+1]; swaps if arr[j] > arr[j+1].
• If no swap occurs in a pass, the array is already sorted — break early.

Quick Sort (advancedSort / quickSort)
Quick Sort is a divide-and-conquer algorithm. It selects a pivot element (here, always the last
element), partitions the array so all values ≤ pivot are to its left and all values > pivot are to its
right, then recursively sorts each partition. The in-place partition makes it memory-efficient.
How It Works — Step by Step
• Choose pivot = arr[high].
• Maintain pointer i starting at low − 1.
• Walk j from low to high − 1; whenever arr[j] ≤ pivot, increment i and swap arr[i] ↔ arr[j].
• Place pivot at i + 1 (its final sorted position).
• Recurse on [low … pivotIndex − 1] and [pivotIndex + 1 … high].

Binary Search (Searcher.search)
Binary Search operates on a sorted array. It repeatedly halves the search range by comparing
the target with the middle element. If the middle element equals the target, the search
succeeds. Otherwise the search continues in the left or right half. This gives it O(log n)
performance, meaning 1,024 elements require at most 10 comparisons.
How It Works — Step by Step
• Set low = 0, high = arr.length − 1.
• Compute mid = low + (high − low) / 2 (avoids integer overflow).
• If arr[mid] == target → return mid.
• If arr[mid] < target → search right half (low = mid + 1).
• If arr[mid] > target → search left half (high = mid − 1).
• Return −1 if target is not found.

Time complexity: <img width="1327" height="220" alt="image" src="https://github.com/user-attachments/assets/e4f86fff-d321-479f-93d1-512ffab35684" />

C. Experimental Results:
<img width="635" height="212" alt="image" src="https://github.com/user-attachments/assets/2e89ebc0-25f5-49ef-9e74-84b899350a6f" />
<img width="628" height="202" alt="image" src="https://github.com/user-attachments/assets/c7caf855-8244-45d5-9164-7523e297c844" />
<img width="636" height="202" alt="image" src="https://github.com/user-attachments/assets/9908bfee-0a29-4a63-ad3e-a765076b4397" />
Different Input Sizes
• Bubble Sort time grows roughly 100× when input size grows 10× on random data —
consistent with O(n²).
• Quick Sort time grows roughly 12–15× when input size grows 10× on random data —
consistent with O(n log n).
• Binary Search time barely changes across all sizes — confirming O(log n).

Sorted vs. Unsorted Arrays
• Bubble Sort: sorted arrays are dramatically faster (early exit cuts the work to O(n)).
• Quick Sort: sorted arrays trigger worst-case behaviour when the pivot is always the last
element.
• Fix: use median-of-three or randomised pivot selection to avoid this worst case in
production code.

D. <img width="655" height="196" alt="image" src="https://github.com/user-attachments/assets/1e49b99e-e2a3-45ac-bd64-7fa1d5969848" />
<img width="699" height="177" alt="image" src="https://github.com/user-attachments/assets/6803e59f-ac9d-41ee-b58a-d340c10a1a09" />

E. Reflection Algorithm EfficiencyThis experiment transformed abstract Big O notation into concrete data. At 1,000 elements, the 44x speed gap between Quick Sort ($O(n \log n)$) and Bubble Sort ($O(n^2)$) proved that algorithmic choice outweighs hardware power. However, "average-case" efficiency is a gamble; Quick Sort’s performance plummeted on sorted data due to unbalanced partitioning, highlighting that benchmarks must account for specific input patterns rather than just raw size.2. Theoretical vs. Practical PerformanceTheory and practice often diverged. At small scales (size 10), CPU caching and JVM optimizations made complexity differences nearly invisible. Furthermore, Binary Search was so fast that measurement "noise" from System.nanoTime() likely influenced the results. This taught us that real-world engineering requires "warm-up" runs and thousands of iterations to filter out background system interference and get statistically meaningful data.3. Implementation ChallengesThe primary hurdle was ensuring "timing fairness." We had to use Arrays.copyOf for every run to ensure algorithms weren't processing data already sorted by a previous test. Additionally, implementing the Quick Sort partition logic revealed a hidden risk: on large sorted arrays, the unbalanced partitions create $O(n)$ recursion depth, which can trigger a StackOverflowError. This underscored the importance of robust pivot selection in production-ready code.



