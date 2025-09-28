package plus.clutch;

import java.util.*;

public class volume6 {
}

//Find the result subtraction, multiplication, division of two integers using + operator.
//Input: 6 and 4
//output:
//addition 6+4 = 10,    subtraction  6+(-4) = 2,   multiplication = 24,   division = 1
//Input : -8 and -4
//Output:
//addition -8+(-4) = -12,    subtraction  (-8)+(-(-4)) = -4,   multiplication = 32,   division = 2
class prob51{

    public class ArithmeticUsingPlus {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter two integers: ");
            int a = sc.nextInt();
            int b = sc.nextInt();

            System.out.println("Addition: " + a + " + " + b + " = " + addition(a, b));
            System.out.println("Subtraction: " + a + " + (" + negate(b) + ") = " + subtraction(a, b));
            System.out.println("Multiplication: " + multiplication(a, b));
            System.out.println("Division: " + division(a, b));
        }

        // Addition using + operator
        public static int addition(int a, int b) {
            return a + b;
        }

        // Subtraction using + operator (a - b = a + (-b))
        public static int subtraction(int a, int b) {
            return a + negate(b);
        }

        // Negate a number
        public static int negate(int n) {
            int neg = 0;
            int d = n > 0 ? -1 : 1;
            while (n != 0) {
                neg += d;
                n += d;
            }
            return neg;
        }

        // Multiplication using repeated addition
        public static int multiplication(int a, int b) {
            int result = 0;
            int absB = b > 0 ? b : negate(b);
            for (int i = 0; i < absB; i++) {
                result += a;
            }
            if (b < 0) result = negate(result);
            return result;
        }

        // Division using repeated subtraction
        public static int division(int a, int b) {
            if (b == 0) throw new ArithmeticException("Division by zero");
            int quotient = 0;
            int absA = a > 0 ? a : negate(a);
            int absB = b > 0 ? b : negate(b);

            while (absA >= absB) {
                absA = subtraction(absA, absB);
                quotient = addition(quotient, 1);
            }

            if ((a < 0 && b > 0) || (a > 0 && b < 0)) quotient = negate(quotient);
            return quotient;
        }
    }

}


//Print all distinct permutations of a given string with duplicate characters.

class prob52{

    public class DistinctPermutations {
        public static void main(String[] args) {
            String s = "aabc";
            Set<String> result = new HashSet<>();
            permute(s.toCharArray(), 0, result);
            for (String str : result) System.out.println(str);
        }

        public static void permute(char[] arr, int index, Set<String> result) {
            if (index == arr.length) {
                result.add(new String(arr));
                return;
            }
            for (int i = index; i < arr.length; i++) {
                swap(arr, i, index);
                permute(arr, index + 1, result);
                swap(arr, i, index);
            }
        }

        public static void swap(char[] arr, int i, int j) {
            char temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }

}

//Given a number, find the next smallest palindrome.

class prob53{
    public class NextPalindrome {
        public static void main(String[] args) {
            int num = 123;
            System.out.println(nextPalindrome(num));
        }

        public static int nextPalindrome(int n) {
            n++;
            while (true) {
                if (isPalindrome(n)) return n;
                n++;
            }
        }

        public static boolean isPalindrome(int n) {
            int orig = n, rev = 0;
            while (n > 0) {
                rev = rev * 10 + n % 10;
                n /= 10;
            }
            return orig == rev;
        }
    }

}

//Given an array with repeated numbers, Find the top three repeated numbers.
//input: array[]={3, 4, 2, 3, 16, 3, 15, 16, 15, 15, 16, 2, 3}
//output: 3, 16, 15

class prob54{

    public class TopThreeRepeated {
        public static void main(String[] args) {
            int[] arr = {3, 4, 2, 3, 16, 3, 15, 16, 15, 15, 16, 2, 3};
            Map<Integer, Integer> freq = new HashMap<>();

            for (int num : arr) freq.put(num, freq.getOrDefault(num, 0) + 1);

            List<Map.Entry<Integer, Integer>> list = new ArrayList<>(freq.entrySet());
            list.sort((a, b) -> b.getValue() - a.getValue()); // Descending frequency

            for (int i = 0; i < 3 && i < list.size(); i++) {
                System.out.print(list.get(i).getKey() + (i < 2 ? ", " : ""));
            }
        }
    }

}

//Given two dimensional matrix of integer and print the rectangle can be formed using given indices and also find the
// sum of the elements in the rectangle
//Input: mat[M][N] = {{1, 2, 3, 4, 6}, {5, 3, 8, 1, 2}, {4, 6, 7, 5, 5}, {2, 4, 8, 9, 4} };
//index = (2, 0) and (3, 4)
//Output:
//Rectangle
//4 6 7 5 5
//2 4 8 9 4
//sum 54

class prob55{

    public class MatrixRectangle {
        public static void main(String[] args) {
            int[][] mat = {
                    {1, 2, 3, 4, 6},
                    {5, 3, 8, 1, 2},
                    {4, 6, 7, 5, 5},
                    {2, 4, 8, 9, 4}
            };

            int r1 = 2, c1 = 0, r2 = 3, c2 = 4;
            int sum = 0;

            System.out.println("Rectangle:");
            for (int i = r1; i <= r2; i++) {
                for (int j = c1; j <= c2; j++) {
                    System.out.print(mat[i][j] + " ");
                    sum += mat[i][j];
                }
                System.out.println();
            }

            System.out.println("Sum: " + sum);
        }
    }

}

//Print the following pattern
//   1
//  3 2
// 6 5 4
//10 9 8 7
//10 9 8 7
// 6 5 4
//  3 2
//   1

class prob56{
    public class NumberPattern {
        public static void main(String[] args) {
            int n = 4; // Number of rows in the upper half
            int num = 1;

            // Upper half
            for (int i = 1; i <= n; i++) {
                // spaces
                for (int j = 1; j <= n - i; j++) System.out.print(" ");
                int start = num;
                num += i;
                for (int j = start + i - 1; j >= start; j--) System.out.print(j + " ");
                System.out.println();
            }

            // Lower half
            num -= n;
            for (int i = n; i >= 1; i--) {
                for (int j = 1; j <= n - i; j++) System.out.print(" ");
                int start = num - i + 1;
                for (int j = num; j >= start; j--) System.out.print(j + " ");
                num -= i;
                System.out.println();
            }
        }
    }
}

//Given an array as input, The condition is if the number is repeated you must add the number and put the next
// index value to 0. If the number is 0 print it at the last.
//Eg: arr[] = { 0, 2, 2, 2, 0, 6, 6, 0, 8}
//Output: 4 2 12 8 0 0 0 0 0 .

class prob57{

    public class SumRepeats {
        public static void main(String[] args) {
            int[] arr = {0, 2, 2, 2, 0, 6, 6, 0, 8};

            int n = arr.length;
            for (int i = 0; i < n - 1; i++) {
                if (arr[i] != 0 && arr[i] == arr[i + 1]) {
                    arr[i] += arr[i + 1];
                    arr[i + 1] = 0;
                }
            }

            // Move zeros to the end
            int[] result = new int[n];
            int idx = 0;
            for (int num : arr) if (num != 0) result[idx++] = num;
            while (idx < n) result[idx++] = 0;

            System.out.println(Arrays.toString(result));
        }
    }

}

//Given two Strings s1 and s2, remove all the characters from s1 which is present in s2.
//Input: s1=”expErIence”, s2=”En”
//output: s1=”exprIece”

class prob58{
    public class RemoveChars {
        public static void main(String[] args) {
            String s1 = "expErIence";
            String s2 = "En";

            StringBuilder sb = new StringBuilder();
            for (char c : s1.toCharArray()) {
                if (s2.indexOf(c) == -1) sb.append(c);
            }

            System.out.println(sb.toString());
        }
    }

}

//Find the next greater element for each element in given array.
//input: array[]={6, 3, 9, 10, 8, 2, 1, 15, 7};
//output: {7, 5, 10, 15, 9, 3, 2, _, 8}
//If we are solving this question using sorting, we need to use any O(nlogn) sorting algorithm.

class prob59{

    public class NextGreater {
        public static void main(String[] args) {
            int[] arr = {6, 3, 9, 10, 8, 2, 1, 15, 7};
            int[] sorted = arr.clone();
            Arrays.sort(sorted);

            int[] result = new int[arr.length];
            for (int i = 0; i < arr.length; i++) {
                int idx = Arrays.binarySearch(sorted, arr[i]);
                if (idx < sorted.length - 1) result[i] = sorted[idx + 1];
                else result[i] = -1; // No greater element
            }

            System.out.println(Arrays.toString(result));
        }
    }

}

//Given an input string and a dictionary of words, find out if the input string can be segmented into a space-separated sequence of dictionary words. See following examples for more details.
//Consider the following dictionary
//{ i, like, sam, sung, samsung, mobile, ice,
//  cream, icecream, man, go, mango}
//
//Input:  ilike
//Output: Yes
//The string can be segmented as "i like".
//
//Input:  ilikesamsung
//Output: Yes
//The string can be segmented as "i like samsung"
//or "i like sam sung".<>

class prob60{

    public class WordBreak {
        public static void main(String[] args) {
            Set<String> dict = new HashSet<>(Arrays.asList(
                    "i", "like", "sam", "sung", "samsung", "mobile",
                    "ice", "cream", "icecream", "man", "go", "mango"
            ));

            String input1 = "ilike";
            String input2 = "ilikesamsung";

            System.out.println(canSegment(input1, dict));  // Output: Yes
            System.out.println(canSegment(input2, dict));  // Output: Yes
        }

        public static String canSegment(String s, Set<String> dict) {
            int n = s.length();
            boolean[] dp = new boolean[n + 1];
            dp[0] = true; // Empty string is segmentable

            for (int i = 1; i <= n; i++) {
                for (int j = 0; j < i; j++) {
                    if (dp[j] && dict.contains(s.substring(j, i))) {
                        dp[i] = true;
                        break;
                    }
                }
            }

            if (dp[n]) return "Yes";
            else return "No";
        }
    }

}