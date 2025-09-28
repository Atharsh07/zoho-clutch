package zoho.medium;
import java.util.*;
public class zoho_program_1 {

}

//product of two numbers
class ProductPairFinder {
    public static void main(String[] args) {
        int[] nums = {10, 5, 7, 6};
        int k = 35;
        int[] result = findProductPair(nums, k);

        if (result != null) {
            System.out.println(result[0] + ", " + result[1]);
        } else {
            System.out.println("No such pair found.");
        }
    }

    public static int[] findProductPair(int[] nums, int k) {
        Set<Integer> seen = new HashSet<>();

        for (int num : nums) {
            if (num == 0) {
                if (k == 0) return new int[]{0, 0};
                continue;
            }
            if (k % num == 0) {
                int pair = k / num;
                if (seen.contains(pair)) {
                    return new int[]{pair, num};
                }
            }
            seen.add(num);
        }

        return null;
    }
}
//even or odd
class OddEvenPlacement {
    public static void main(String[] args) {
        int[] arr = {5, 4, 8, 6, 1, 3};
        int n = arr.length;

        List<Integer> evens = new ArrayList<>();
        List<Integer> odds = new ArrayList<>();

        for (int num : arr) {
            if (num % 2 == 0) {
                evens.add(num);
            } else {
                odds.add(num);
            }
        }

        if (evens.size() != odds.size()) {
            System.out.println("NO");
            return;
        }

        int[] result = new int[n];
        int evenIdx = 0, oddIdx = 1;

        for (int e : evens) {
            result[evenIdx] = e;
            evenIdx += 2;
        }
        for (int o : odds) {
            result[oddIdx] = o;
            oddIdx += 2;
        }

        System.out.print("YES, [");
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i]);
            if (i != result.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }
}
//Remove duplicates from the array
class RemoveDuplicatesTransform {
    public static void main(String[] args) {
        int[] arr = {6, 8, 8, 8, 46, 6, 32};
        transformArray(arr);
        System.out.println(Arrays.toString(arr));
    }

    public static void transformArray(int[] arr) {
        boolean changed;

        do {
            changed = false;
            Map<Integer, List<Integer>> positions = new HashMap<>();

            // Build a map of value -> list of indices
            for (int i = 0; i < arr.length; i++) {
                positions.computeIfAbsent(arr[i], k -> new ArrayList<>()).add(i);
            }

            int uniqueCount = positions.size();

            // Find first duplicate group and process it
            for (Map.Entry<Integer, List<Integer>> entry : positions.entrySet()) {
                List<Integer> idxList = entry.getValue();
                if (idxList.size() > 1) {
                    for (int j = 1; j < idxList.size(); j++) {
                        int index = idxList.get(j);
                        if (uniqueCount % 2 == 0) {
                            arr[index] += 10;
                        } else {
                            arr[index] *= 2;
                        }
                    }
                    changed = true;
                    break;  // Only process one group per pass
                }
            }
        } while (changed);
    }
}
//ArraySort
class PartialSortBySecondArray {
    public static void main(String[] args) {
        int[] A = {10, 3, 9, 2, 45, 56, 32, 15, 74, 99, 65, 98, 25};
        int[] B = {2, 45, 32, 15, 99};

        sortAccordingToSecondArray(A, B);

        System.out.println("Output array = " + Arrays.toString(A));
    }

    public static void sortAccordingToSecondArray(int[] A, int[] B) {
        Set<Integer> bSet = new HashSet<>();
        Map<Integer, Integer> bOrder = new HashMap<>();
        for (int i = 0; i < B.length; i++) {
            bSet.add(B[i]);
            bOrder.put(B[i], i); // Maintain order of B
        }

        List<Integer> indices = new ArrayList<>();
        List<Integer> toSort = new ArrayList<>();

        // Collect values from A that are in B
        for (int i = 0; i < A.length; i++) {
            if (bSet.contains(A[i])) {
                indices.add(i);
                toSort.add(A[i]);
            }
        }

        System.out.println(bOrder);
        // Sort based on B's order
        toSort.sort(Comparator.comparingInt(bOrder :: get));
        // Put sorted elements back in A
        for (int i = 0; i < indices.size(); i++) {
            A[indices.get(i)] = toSort.get(i);
        }
    }
}


