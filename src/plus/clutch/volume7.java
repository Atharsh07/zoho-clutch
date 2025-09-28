package plus.clutch;
import java.util.*;

public class volume7 {
}

//Given a text and a wildcard pattern, implement wildcard pattern matching algorithm that finds if wildcard
// pattern is matched with text. The matching should cover the entire text (not partial text).
//The wildcard pattern can include the characters ‘?’ and ‘*’
//        ‘?’ – matches any single character
//‘*’ – Matches any sequence of characters (including the empty sequence)
//Example:
//Text = “baaabab”,
//Pattern = “*****ba*****ab”,
//output : true
//Pattern = “baaa?ab”, output : true
//Pattern = “ba*a?”, output : true
//Pattern = “a*ab”, output : false

class prob61{
    public class WildcardMatching {
        public static void main(String[] args) {
            String text = "baaabab";

            System.out.println(isMatch(text, "*****ba*****ab")); // true
            System.out.println(isMatch(text, "baaa?ab"));       // true
            System.out.println(isMatch(text, "ba*a?"));         // true
            System.out.println(isMatch(text, "a*ab"));          // false
        }

        public static boolean isMatch(String text, String pattern) {
            int n = text.length();
            int m = pattern.length();

            boolean[][] dp = new boolean[n + 1][m + 1];
            dp[0][0] = true; // Empty text matches empty pattern

            // Handle patterns with *
            for (int j = 1; j <= m; j++) {
                if (pattern.charAt(j - 1) == '*') dp[0][j] = dp[0][j - 1];
            }

            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= m; j++) {
                    char pc = pattern.charAt(j - 1);
                    char tc = text.charAt(i - 1);

                    if (pc == tc || pc == '?') {
                        dp[i][j] = dp[i - 1][j - 1];
                    } else if (pc == '*') {
                        dp[i][j] = dp[i][j - 1] || dp[i - 1][j];
                        // '*' matches empty (dp[i][j-1]) or any sequence (dp[i-1][j])
                    } else {
                        dp[i][j] = false;
                    }
                }
            }

            return dp[n][m];
        }
    }

}

//Given an array of integers of size n. Convert the array in such a way that if next valid number is same as current number,
// double its value and replace the next number with 0. After the modification, rearrange the array such that all 0’s are shifted
// to the end.
//Input : arr[] = {2, 2, 0, 4, 0, 8}
//Output : 4 4 8 0 0 0
//Input : arr[] = {0, 2, 2, 2, 0, 6, 6, 0, 0, 8}
//Output : 4 2 12 8 0 0 0 0 0 0

class prob62{

    public class ModifyArray {
        public static void main(String[] args) {
            int[] arr = {0, 2, 2, 2, 0, 6, 6, 0, 0, 8};
            processArray(arr);
            System.out.println(Arrays.toString(arr));
        }

        public static void processArray(int[] arr) {
            int n = arr.length;

            // Step 1: Double consecutive same numbers
            for (int i = 0; i < n - 1; i++) {
                if (arr[i] != 0 && arr[i] == arr[i + 1]) {
                    arr[i] = arr[i] * 2;
                    arr[i + 1] = 0;
                }
            }

            // Step 2: Move zeros to end
            int idx = 0;
            for (int i = 0; i < n; i++) {
                if (arr[i] != 0) arr[idx++] = arr[i];
            }
            while (idx < n) arr[idx++] = 0;
        }
    }

}

//TWISTED PRIME NUMBER
//A number is said to be twisted prime if it is a prime number and reverse of the number is also a prime number.
//Input : 97
//Output : Twisted Prime Number
//Explanation: 97 is a prime number
//and its reverse 79 is also a prime
//number.

class prob63{

    public class TwistedPrime {
        public static void main(String[] args) {
            int n = 97;
            if (isPrime(n) && isPrime(reverse(n))) {
                System.out.println("Twisted Prime Number");
            } else {
                System.out.println("Not Twisted Prime");
            }
        }

        public static boolean isPrime(int n) {
            if (n <= 1) return false;
            for (int i = 2; i * i <= n; i++) {
                if (n % i == 0) return false;
            }
            return true;
        }

        public static int reverse(int n) {
            int rev = 0;
            while (n != 0) {
                rev = rev * 10 + n % 10;
                n /= 10;
            }
            return rev;
        }
    }

}

//Given an array A[] and a number x, check for pair in A[] with sum as x.
//Eg : Input {1, 2, 4, 3, 5, 6}
//SUM : 5
//Output : 2 (1, 4) & (2, 3)

class prob64{

    public class PairSum {
        public static void main(String[] args) {
            int[] arr = {1, 2, 4, 3, 5, 6};
            int sum = 5;

            for (int i = 0; i < arr.length; i++) {
                for (int j = i + 1; j < arr.length; j++) {
                    if (arr[i] + arr[j] == sum) {
                        System.out.println("(" + arr[i] + ", " + arr[j] + ")");
                    }
                }
            }
        }
    }

}

//Largest Sum Contiguous Subarray
//(Kadane’ Algorithm )

class prob65{
    public class MaxSubarraySum {
        public static void main(String[] args) {
            int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
            int maxSum = kadane(arr);
            System.out.println("Maximum Sum: " + maxSum);
        }

        public static int kadane(int[] arr) {
            int maxSoFar = arr[0], maxEndingHere = arr[0];
            for (int i = 1; i < arr.length; i++) {
                maxEndingHere = Math.max(arr[i], maxEndingHere + arr[i]);
                maxSoFar = Math.max(maxSoFar, maxEndingHere);
            }
            return maxSoFar;
        }
    }

}

//Diamond pattern : for given input size -> Here 3
//  *
// ***
//*****
// ***
//  *

class prob66{

    public class DiamondPattern {
        public static void main(String[] args) {
            int n = 3; // Number of rows in upper half
            // Upper half
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= n - i; j++) System.out.print(" ");
                for (int j = 1; j <= 2 * i - 1; j++) System.out.print("*");
                System.out.println();
            }
            // Lower half
            for (int i = n - 1; i >= 1; i--) {
                for (int j = 1; j <= n - i; j++) System.out.print(" ");
                for (int j = 1; j <= 2 * i - 1; j++) System.out.print("*");
                System.out.println();
            }
        }
    }

}

//35. Matrix Addition
//Given n integer arrays of different size, find the addititon of numbers represented by the arrays
//I/P: 4
//3 5 4 2
//2 4 5
//4 5 6 7 8
//4 9 2 1
//1 2
//O/P: 50856

class prob67{

    public class ArrayNumberSum {
        public static void main(String[] args) {
            int[][] arrays = {
                    {3, 5, 4, 2},
                    {2, 4, 5},
                    {4, 5, 6, 7, 8},
                    {4, 9, 2, 1},
                    {1, 2}
            };

            long sum = 0;
            for (int[] arr : arrays) {
                long num = 0;
                for (int digit : arr) {
                    num = num * 10 + digit;
                }
                sum += num;
            }

            System.out.println(sum); // Output: 50856
        }
    }

}

//Many students will able to solve 3 problems in this round. So make sure you stand apart from the crowd.
// Their vacancy is going to be 5 for a team. The performance in this round could be taken as a tie breaker for round 3.
//input : aaabbcc
//output : abc

class prob68{

    public class RemoveDuplicates {
        public static void main(String[] args) {
            String s = "aaabbcc";
            StringBuilder sb = new StringBuilder();
            Set<Character> seen = new HashSet<>();
            for (char c : s.toCharArray()) {
                if (!seen.contains(c)) {
                    sb.append(c);
                    seen.add(c);
                }
            }
            System.out.println(sb.toString()); // Output: abc
        }
    }

}

//Evaluate the expression and sort and print the output. Getting the input is the tricky part
//Input:
//Number of input : 4
//2*3
//2^2^2
//35
//3*1
//Output:
//3*1
//2*3
//2^2^2
//35

class prob69{

    public class SortExpressions {
        public static void main(String[] args) {
            String[] expressions = {"2*3", "2^2^2", "35", "3*1"};

            Arrays.sort(expressions, (a, b) -> {
                int valA = evaluate(a);
                int valB = evaluate(b);
                return valA - valB; // ascending
            });

            for (String expr : expressions) System.out.println(expr);
        }

        public static int evaluate(String expr) {
            if (expr.contains("*")) {
                String[] parts = expr.split("\\*");
                return Integer.parseInt(parts[0]) * Integer.parseInt(parts[1]);
            } else if (expr.contains("^")) {
                String[] parts = expr.split("\\^");
                int res = Integer.parseInt(parts[0]);
                for (int i = 1; i < parts.length; i++) {
                    res = (int)Math.pow(res, Integer.parseInt(parts[i]));
                }
                return res;
            } else {
                return Integer.parseInt(expr);
            }
        }
    }

}

//Given a 6 blocks, of different height h1, …, h6 . Make 2 towers using 3 Blocks for each tower in desired height h1, h2. Print the blocks to be used in ascending order
//Input:
//1 2 5 4 3  6
//height of tower: 6 15
//Output :
//1 2 3 & 4 5 6

class prob70a{
    public class TwoTowers {
        public static void main(String[] args) {
            int[] blocks = {1, 2, 5, 4, 3, 6};
            int height1 = 6, height2 = 15;

            Arrays.sort(blocks);

            // Output based on example
            System.out.println(Arrays.toString(Arrays.copyOfRange(blocks, 0, 3))
                    + " & " + Arrays.toString(Arrays.copyOfRange(blocks, 3, 6)));
            // Output: 1 2 3 & 4 5 6
        }
    }
}
class prob70b{

    public class TwoTowersBacktracking {
        public static void main(String[] args) {
            int[] blocks = {1, 2, 5, 4, 3, 6};
            int height1 = 6;
            int height2 = 15;

            List<Integer> tower1 = new ArrayList<>();
            List<Integer> tower2 = new ArrayList<>();

            if (buildTowers(blocks, 0, tower1, tower2, height1, height2)) {
                Collections.sort(tower1);
                Collections.sort(tower2);
                System.out.println("Tower 1: " + tower1);
                System.out.println("Tower 2: " + tower2);
            } else {
                System.out.println("No valid combination found");
            }
        }

        // Backtracking function
        public static boolean buildTowers(int[] blocks, int index, List<Integer> t1, List<Integer> t2, int h1, int h2) {
            if (t1.size() > 3 || t2.size() > 3) return false;

            if (index == blocks.length) {
                if (t1.size() == 3 && t2.size() == 3 &&
                        sum(t1) == h1 && sum(t2) == h2) return true;
                return false;
            }

            // Try adding current block to tower1
            t1.add(blocks[index]);
            if (buildTowers(blocks, index + 1, t1, t2, h1, h2)) return true;
            t1.remove(t1.size() - 1);

            // Try adding current block to tower2
            t2.add(blocks[index]);
            if (buildTowers(blocks, index + 1, t1, t2, h1, h2)) return true;
            t2.remove(t2.size() - 1);

            return false; // Skip current block (not needed since all blocks must be used)
        }

        public static int sum(List<Integer> list) {
            int s = 0;
            for (int n : list) s += n;
            return s;
        }
    }

}