package plus.clutch;
import java.util.*;
public class main {
}


//106) Given a string, change the order of words in the string (last string should come first).
//Should use RECURSION
//Sample:   one two three
//Output :  three two one

class prob1{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String s = in.nextLine();
        System.out.println(solve(s));
    }
    static String solve(String s){
        if(!s.contains(" ")){
            return s;
        }

        int index = s.indexOf(" ");
        String s1 = s.substring(0, index);
        String rest = s.substring(index + 1);

        return solve(rest) + " " + s1;
    }
}

//Given a 2D grid of characters, you have to search for all the words in a dictionary by
//moving only along two directions, either right or down. Print the word if it occurs.
//
//Sample :
//a   z  o   l
//n   x  h   o
//v   y   i   v
//o   r   s  e
//Dictionary = {van, zoho, love, are, is}
//
//Output:
//zoho
//        love
//Is


class prob2{
    static int rows, cols;
    static Set<String> dic = new HashSet<>();
    static Set<String> found = new HashSet<>();
    public static void main(String[] args) {
        char[][] grid = {
                {'a','z','o','l'},
                {'n','x','h','o'},
                {'v','y','i','v'},
                {'o','r','s','e'}
            };
        dic.add("van");
        dic.add("zoho");
        dic.add("love");
        dic.add("are");
        dic.add("is");
        rows = grid.length;
        cols = grid[0].length;

        for(int i = 0; i<rows; i++){
            for(int j = 0; j<cols; j++){
                search(grid, i, j, "");
            }
        }
        for(String word : found){
            System.out.println(word);
        }
    }

    static void search(char[][] grid, int i, int j, String path){
        if(i<0  || j<0 || i>=rows || j>=cols) return;
        path += grid[i][j];
        if(dic.contains(path)){
            found.add(path);
        }
        search(grid, i, j+1, path );
        search(grid, i+1, j, path);
     }
}


//Given a string, we have to reverse the string without changing the position of punctuations and spaces.
//
//Sample:   house no : 123@ cbe
//Output:    ebc32 1o :  nes@ uoh

class prob3{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String s = in.nextLine();

        char[] arr = s.toCharArray();
        int left = 0, right = arr.length - 1;

        while(left < right){
            if(!Character.isLetterOrDigit(arr[left])){
                left++;
            }
            else if(!Character.isLetterOrDigit(arr[right])){
                right--;
            }
            else{
                char temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
        }

        System.out.println(new String(arr));

    }
}


//Find the largest sum contiguous subarray which should not have negative numbers. We have to print the sum and the corresponding array elements which brought up the
//sum.
//Sample:
//Array : {¬2, 7, 5, ¬1, 3, 2, 9, ¬7}
//Output:
//     Sum : 14
//     Elements : 3, 2, 9

class prob4{
    public static void main(String[] args) {
        int[] arr = {-2, 7, 5, -1, 3, 2, 9, -7};
        int maxSum = 0;
        int currSum = 0;
        List<Integer> maxSubarray = new ArrayList<>();
        List<Integer> tempSubarray = new ArrayList<>();

        for(int num : arr){
            if(num >= 0){
                currSum+=num;
                tempSubarray.add(num);
            }else{
                if(currSum > maxSum){
                    maxSum = currSum;
                    maxSubarray = new ArrayList<>(tempSubarray);
                }
                currSum = 0;
                tempSubarray.clear();
            }
        }

        if(currSum > maxSum){
            maxSum = currSum;
            maxSubarray = new ArrayList<>(tempSubarray);
        }
        System.out.println("Sum : " + maxSum);
        System.out.println("Element : " + maxSubarray);
    }
}


//Given an array of positive integers. The output should be the number of occurrences of each number.
//        Example:
//Input: {2, 3, 2, 6, 1, 6, 2}
//Output:
//        1 – 1
//        2 – 3
//        3 – 1

class prob5{
    public static void main(String[] args) {
        int[] arr = {2, 3, 2, 6, 1, 6, 2};

        HashMap<Integer, Integer> map = new HashMap<>();
        for(int num : arr){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            System.out.println(entry.getKey() + "-" + entry.getValue());
        }
    }
}


//Given a few pairs of names in the order child, father. The input is a person name and level number. The output should be the number of children in that particular level for the person given.
//        Example:
//Input:
//        [
//        {Ram, Syam},
//        {Akil, Syam},
//        {Nikil, Ram},
//        {Subhash, Ram},
//        {Karthik, Akil}
//        ];
//
//Syam 2
//Output: 3 (Syam has Ram and Akil in level 1 and in level 2 he have Nikil, Subhash, Karthik. So the answer is 3).


class prob6{
    public static void main(String[] args) {
        List<String[]> pairs = Arrays.asList(
                new String[]{"Ram", "Syam"},
                new String[]{"Akil", "Syam"},
                new String[]{"Nikil", "Ram"},
                new String[]{"Subhash", "Ram"},
                new String[]{"Karthik", "Akil"}
        );

        String person = "Syam";
        int level = 2;

        int result = countChildrenAtLevel(pairs, person, level);
        System.out.println(result);
    }
    public static int countChildrenAtLevel(List<String[]> pairs, String person, int level) {
        // Build parent -> children map
        Map<String, List<String>> tree = new HashMap<>();
        for (String[] pair : pairs) {
            String child = pair[0];
            String parent = pair[1];
            tree.computeIfAbsent(parent, k -> new ArrayList<>()).add(child);
        }

        // BFS
        Queue<String> queue = new LinkedList<>();
        queue.add(person);
        int currentLevel = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            currentLevel++;

            List<String> currentChildren = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                String parent = queue.poll();
                if (tree.containsKey(parent)) {
                    currentChildren.addAll(tree.get(parent));
                }
            }

            // If we reached the target level
            if (currentLevel == level) {
                return currentChildren.size();
            }

            // Push children for next level
            queue.addAll(currentChildren);
        }

        return 0; // If no children at that level
    }
}

//It is a program to implement Least Recently Used (LRU) concept. Given a key, if it is already existed then it should be
//marked as recently used otherwise a value should be stored which is given as input and marked as recently used. The capacity is
//to store only 10 key, value pairs. If the table is full and given a new key; the key,
//value pair which is not recently used should be deleted which gives feasibility to store the new key, value pair.
class LRUCache<K, V> extends LinkedHashMap<K, V> {
    private final int capacity;

    // accessOrder = true → orders by access (recently used goes to end)
    public LRUCache(int capacity) {
        super(capacity, 0.75f, true);
        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > capacity; // remove least recently used if full
    }
}
class LRUExample {
    public static void main(String[] args) {
        LRUCache<Integer, String> cache = new LRUCache<>(10);

        // Insert 10 key-value pairs
        for (int i = 1; i <= 10; i++) {
            cache.put(i, "Value" + i);
        }
        System.out.println("Cache after 10 inserts: " + cache);

        // Access some keys
        cache.get(3);  // mark key 3 as recently used
        cache.get(7);  // mark key 7 as recently used

        // Insert new key -> LRU (least recently used) gets removed
        cache.put(11, "Value11");

        System.out.println("Cache after inserting key=11: " + cache);
    }
}


//Given an odd length word which should be printed from the middle of the word.
//The output should be in the following pattern.
//Example:
//Input: PROGRAM
//Output:
//          G
//        GR
//       GRA
//      GRAM
//     GRAMP
//    GRAMPR
//GRAMPRO

class prob8{
    public static void main(String[] args) {
        String word = "PROGRAM";
        int n = word.length();
        int mid = n / 2;
        StringBuilder left = new StringBuilder();
        StringBuilder right = new StringBuilder();

        String middle = "" + word.charAt(mid);
        System.out.printf("%" + n + "s%n", middle);
        for (int step = 1; step < n; step++) {
            if (step % 2 == 1) {
                // odd step → expand to right
                right.append(word.charAt(mid + (step + 1) / 2));
            } else {
                // even step → expand to left
                left.insert(0, word.charAt(mid - step / 2));
            }

            String current = left.toString() + middle + right.toString();
            System.out.printf("%" + n + "s%n", current);
        }
    }
}


//Given unsorted array find all combination of the element for a given sum. Order should be maintained.
//Input :
//    8 3 4 7 9 N=7
//Output
//{3 4 } {7}

class prob9{
    public static void main(String[] args) {
        int[] arr = {8, 3, 4, 7, 9};
        int N = 7;
        findCombinations(arr, N, 0, new ArrayList<>());
    }
    public static void findCombinations(int[] arr, int target, int index, List<Integer> current){
        if (target == 0) {
            System.out.print("{ ");
            for (int num : current) {
                System.out.print(num + " ");
            }
            System.out.print("} ");
            return;
        }
        if(index >= arr.length || target < 0){
            return;
        }

        current.add(arr[index]);
        findCombinations(arr, target-arr[index], index + 1 , current);

        current.remove(current.size() - 1);
        findCombinations(arr, target, index + 1, current);
    }
}


//Given array find maximum sum of contiguous sub array
//{-2 -3 4 -1 -2 1 5 -3}
//output 7 elements [ 4 -1 -2 1 5]

class prob10{
    public static void main(String[] args) {
        int[] arr = {-2, -3, 4, -1, -2, 1, 5, -3};
        int maxSum = Integer.MIN_VALUE;
        int currSum = 0;
        int start = 0, end = 0, s = 0;
        for(int i = 0; i<arr.length; i++){
            currSum += arr[i];
            if(currSum > maxSum){
                maxSum = currSum;
                start = s;
                end = i;
            }
            if(currSum < 0){
                currSum = 0;
                s = i + 1;
            }
        }
        System.out.println("Maximum Sum = " + maxSum);
        System.out.print("Elements = [ ");
        for (int i = start; i <= end; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println("]");
    }
}




