package plus.clutch;
import java.util.*;

public class volume4 {
}

//Print only numbers which is present in Fibonacci series (0 1 1 2 3 5 8 ……..)
//Example:
//Input: 2 10 4 8
//Output: 2 8
//Input: 1 10 6 8 13 21
//Output: 1 8 13 21

class prob31{
    public class FibonacciFilter {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter size of array: ");
            int n = sc.nextInt();
            int[] arr = new int[n];

            System.out.print("Enter elements: ");
            int maxNum = 0;
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
                if (arr[i] > maxNum) maxNum = arr[i];
            }

            Set<Integer> fibSet = generateFibonacciUpTo(maxNum);

            // Print numbers present in Fibonacci series
            for (int num : arr) {
                if (fibSet.contains(num)) {
                    System.out.print(num + " ");
                }
            }
        }

        // Generate all Fibonacci numbers up to 'max' and store in a set
        public static Set<Integer> generateFibonacciUpTo(int max) {
            Set<Integer> fibSet = new HashSet<>();
            int a = 0, b = 1;
            fibSet.add(a);
            if (max >= 1) fibSet.add(b);

            while (true) {
                int c = a + b;
                if (c > max) break;
                fibSet.add(c);
                a = b;
                b = c;
            }

            return fibSet;
        }
    }

}

//Print second frequently occurring number in given series
//Example :
//Input: 1 1 2 3 1 2 4
//Output: 2
//Explanation: 1 occurs 3 times, 2 occurs 2 times, 3 occurs 1 time and 4 occurs 1 time. Hence second
// frequently occurring number in given series is 2

class prob32{
    public class SecondMostFrequent {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter size of array: ");
            int n = sc.nextInt();
            int[] arr = new int[n];

            System.out.print("Enter elements: ");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            findSecondMostFrequent(arr);
        }

        public static void findSecondMostFrequent(int[] arr) {
            Map<Integer, Integer> freqMap = new HashMap<>();

            // Count frequency of each number
            for (int num : arr) {
                freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
            }

            // Convert frequencies to a list and sort by frequency in descending order
            List<Map.Entry<Integer, Integer>> freqList = new ArrayList<>(freqMap.entrySet());
            freqList.sort((a, b) -> b.getValue() - a.getValue());

            if (freqList.size() < 2) {
                System.out.println("No second frequent number");
            } else {
                int maxFreq = freqList.get(0).getValue();
                // Find first entry with frequency less than maxFreq
                for (Map.Entry<Integer, Integer> entry : freqList) {
                    if (entry.getValue() < maxFreq) {
                        System.out.println(entry.getKey());
                        return;
                    }
                }
                System.out.println("No second frequent number");
            }
        }
    }

}

//Print true if second string is a substring of first string, else print false.
//Note : * symbol can replace n number of characters
//Input : Spoon  Sp*n  Output : TRUE
//    Zoho     *o*o  Output : TRUE
//    Man       n*     Output : FALSE
//    Subline  line   Output : TRUE

class prob33{
    public class SubstringWithWildcard {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter first string: ");
            String str1 = sc.nextLine();

            System.out.print("Enter second string (pattern): ");
            String pattern = sc.nextLine();

            boolean result = isSubstringWithWildcard(str1, pattern);
            System.out.println(result ? "TRUE" : "FALSE");
        }

        public static boolean isSubstringWithWildcard(String str, String pattern) {
            // Convert the pattern with '*' into regex
            String regex = pattern.replace("*", ".*");

            // Check if regex matches any substring
            return str.matches(".*" + regex + ".*");
        }
    }

}

//Sort the array elements in descending order according to their frequency of occurrence
//Input : [ 2 2 3 4 5 12 2 3 3 3 12 ]
//Output : 3 3 3 3 2 2 2 12 12 4 5
//Explanation : 3 occurred 4 times, 2 occurred 3 times, 12 occurred 2 times, 4 occurred 1 time, 5 occurred 1 time
//Input : [ 0 -1 2 1 0 ]
//Output : 0 0 -1 1 2
//Note : sort single occurrence elements in ascending order

class prob34{

    public class FrequencySort {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter size of array: ");
            int n = sc.nextInt();
            int[] arr = new int[n];

            System.out.print("Enter elements: ");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            sortByFrequency(arr);
        }

        public static void sortByFrequency(int[] arr) {
            Map<Integer, Integer> freqMap = new HashMap<>();

            // Count frequency of each element
            for (int num : arr) {
                freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
            }

            // Convert array elements to Integer list for sorting
            List<Integer> list = new ArrayList<>();
            for (int num : arr) list.add(num);

            // Sort by frequency (desc), then by value (asc) for same frequency
            list.sort((a, b) -> {
                int freqCompare = freqMap.get(b) - freqMap.get(a);
                if (freqCompare == 0) return a - b;
                else return freqCompare;
            });

            // Print sorted array
            for (int num : list) {
                System.out.print(num + " ");
            }
        }
    }

}

//Find the least prime number that can be added with first array element that makes them divisible by second
// array elements at respective index (check for prime numbers under 1000, if exist return -1 as answer) &
// (Consider 1 as prime number)
//Input : [ 20, 7 ]
//    [ 11, 5 ]
//Output : [ 1, 3 ]
//
//Explanation :
//(20 + ?) % 11
//( 7 + ?) % 5

class prob35{
    public class LeastPrimeAddition {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            // Input first array
            System.out.print("Enter size of arrays: ");
            int n = sc.nextInt();
            int[] arr1 = new int[n];
            int[] arr2 = new int[n];

            System.out.println("Enter first array elements:");
            for (int i = 0; i < n; i++) arr1[i] = sc.nextInt();

            System.out.println("Enter second array elements:");
            for (int i = 0; i < n; i++) arr2[i] = sc.nextInt();

            int[] result = findLeastPrimes(arr1, arr2);
            System.out.println(Arrays.toString(result));
        }

        public static int[] findLeastPrimes(int[] arr1, int[] arr2) {
            int n = arr1.length;
            int[] res = new int[n];

            for (int i = 0; i < n; i++) {
                int num = arr1[i];
                int div = arr2[i];
                int found = -1;

                for (int p : primesUnder1000()) {
                    if ((num + p) % div == 0) {
                        found = p;
                        break;
                    }
                }

                res[i] = found;
            }

            return res;
        }

        // Returns list of primes under 1000, considering 1 as prime
        public static List<Integer> primesUnder1000() {
            List<Integer> primes = new ArrayList<>();
            primes.add(1); // Consider 1 as prime
            for (int i = 2; i < 1000; i++) {
                if (isPrime(i)) primes.add(i);
            }
            return primes;
        }

        public static boolean isPrime(int num) {
            if (num < 2) return false;
            for (int i = 2; i * i <= num; i++) {
                if (num % i == 0) return false;
            }
            return true;
        }
    }

}

//Find the extra element and its index
//Input : [ 10, 20, 30, 12, 5 ]
//    [ 10, 5, 30, 20 ]
//Output : 12 is the extra element in array 1 at index 4
//
//Input : [ -1, 0, 3, 2 ]
//    [ 3, 4, 0, -1, 2 ]
//Output : 4 is the extra element in array 3 at index 5

class prob36{

    public class ExtraElementFinder {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            // Input first array
            System.out.print("Enter size of array 1: ");
            int n1 = sc.nextInt();
            int[] arr1 = new int[n1];
            System.out.println("Enter elements of array 1:");
            for (int i = 0; i < n1; i++) arr1[i] = sc.nextInt();

            // Input second array
            System.out.print("Enter size of array 2: ");
            int n2 = sc.nextInt();
            int[] arr2 = new int[n2];
            System.out.println("Enter elements of array 2:");
            for (int i = 0; i < n2; i++) arr2[i] = sc.nextInt();

            findExtraElement(arr1, arr2);
        }

        public static void findExtraElement(int[] arr1, int[] arr2) {
            Map<Integer, Integer> countMap = new HashMap<>();

            // Count elements of second array
            for (int num : arr2) {
                countMap.put(num, countMap.getOrDefault(num, 0) + 1);
            }

            int extra = 0, index = -1;

            // Check which element in arr1 or arr2 is extra
            if (arr1.length > arr2.length) {
                for (int i = 0; i < arr1.length; i++) {
                    if (!countMap.containsKey(arr1[i]) || countMap.get(arr1[i]) == 0) {
                        extra = arr1[i];
                        index = i;
                        break;
                    } else {
                        countMap.put(arr1[i], countMap.get(arr1[i]) - 1);
                    }
                }
                System.out.println(extra + " is the extra element in array 1 at index " + index);
            } else {
                // Extra element is in arr2
                countMap.clear();
                for (int num : arr1) {
                    countMap.put(num, countMap.getOrDefault(num, 0) + 1);
                }
                for (int i = 0; i < arr2.length; i++) {
                    if (!countMap.containsKey(arr2[i]) || countMap.get(arr2[i]) == 0) {
                        extra = arr2[i];
                        index = i;
                        break;
                    } else {
                        countMap.put(arr2[i], countMap.get(arr2[i]) - 1);
                    }
                }
                System.out.println(extra + " is the extra element in array 2 at index " + index);
            }
        }
    }

}

//It’s about anagram.i/p was array of strings .and a word was given to find whether it has anagram in given array.
//I/p catch, got, tiger, mat, eat, Pat, tap, tea
//Word: ate
//O/p eat, tea

class prob37{
    public class AnagramFinder {
        public static void main(String[] args) {
            String[] arr = {"catch", "got", "tiger", "mat", "eat", "Pat", "tap", "tea"};
            String word = "ate";

            for (String s : arr) {
                if (isAnagram(s.toLowerCase(), word.toLowerCase())) {
                    System.out.println(s);
                }
            }
        }

        public static boolean isAnagram(String a, String b) {
            if (a.length() != b.length()) return false;
            char[] c1 = a.toCharArray();
            char[] c2 = b.toCharArray();
            Arrays.sort(c1);
            Arrays.sort(c2);
            return Arrays.equals(c1, c2);
        }
    }
}

//array of numbers were given to find a number which has same sum of numbers in it’s either side.
//I/p 1, 2, 3, 7, 6
//O/p 7(has 1+ 2+3 in left 6 in right)

class prob38{
    public class EquilibriumNumber {
        public static void main(String[] args) {
            int[] arr = {1, 2, 3, 7, 6};

            for (int i = 0; i < arr.length; i++) {
                int left = 0, right = 0;
                for (int j = 0; j < i; j++) left += arr[j];
                for (int j = i + 1; j < arr.length; j++) right += arr[j];
                if (left == right) {
                    System.out.println(arr[i]);
                    break;
                }
            }
        }
    }

}

//prime number – print n prime numbers

class prob39{
    public class NPrimes {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter n: ");
            int n = sc.nextInt();

            int count = 0, num = 2;
            while (count < n) {
                if (isPrime(num)) {
                    System.out.print(num + " ");
                    count++;
                }
                num++;
            }
        }

        public static boolean isPrime(int num) {
            if (num < 2) return false;
            for (int i = 2; i * i <= num; i++) if (num % i == 0) return false;
            return true;
        }
    }

}

//prime factor – sort the array based on the minimum factor they have.

class prob40{

    public class SortByMinPrimeFactor {
        public static void main(String[] args) {
            int[] arr = {10, 15, 21, 8, 6};
            Integer[] a = Arrays.stream(arr).boxed().toArray(Integer[]::new);

            Arrays.sort(a, (x, y) -> minPrimeFactor(x) - minPrimeFactor(y));

            System.out.println(Arrays.toString(a));
        }

        public static int minPrimeFactor(int num) {
            if (num < 2) return num;
            for (int i = 2; i <= num; i++) {
                if (num % i == 0) return i;
            }
            return num;
        }
    }

}
