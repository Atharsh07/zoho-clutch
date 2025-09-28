package plus.clutch;
import java.util.*;

public class volume10 {
}

//Given an array of integers, compute the maximum value for each integer in the index, by either summing all the
// digits or multiplying all the digits. (Choose which operation gives the maximum value)
//•	Input:
//•	5
//•	120 24 71 10 59
//•	Output:
//•	3 8 8 1 45
//Explanation: For index 0, the integer is 120. Summing the digits will give 3, and whereas Multiplying the digits gives 0.
// Thus, maximum of this two is 3.
//. 18. -1 represents ocean and 1 represents land find the number of islands in the given matrix.

class prob91{
    public class MaxDigitOp {
        public static void main(String[] args) {
            int[] arr = {120, 24, 71, 10, 59};

            for (int num : arr) {
                int sum = 0, prod = 1, n = num;
                if (n == 0) prod = 0;
                while (n > 0) {
                    int digit = n % 10;
                    sum += digit;
                    prod *= digit;
                    n /= 10;
                }
                System.out.print(Math.max(sum, prod) + " ");
            }
        }
    }

}

//Input:   n*n matrix
//       1 -1 -1  1
//      -1  1 -1  1
//      -1 -1  1 -1
//      -1 -1 -1  1
//Output: 2 (two islands that I have
//bold in matrix at 1, 1 and 2, 2)

class prob92{

    public class CountIslands {
        public static void main(String[] args) {
            int[][] mat = {
                    {1, -1, -1, 1},
                    {-1, 1, -1, 1},
                    {-1, -1, 1, -1},
                    {-1, -1, -1, 1}
            };

            System.out.println("Number of islands: " + countIslands(mat));
        }

        static int countIslands(int[][] mat) {
            int n = mat.length;
            boolean[][] visited = new boolean[n][n];
            int count = 0;

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (mat[i][j] == 1 && !visited[i][j]) {
                        dfs(mat, visited, i, j);
                        count++;
                    }
                }
            }
            return count;
        }

        static void dfs(int[][] mat, boolean[][] vis, int i, int j) {
            int n = mat.length;
            if (i < 0 || j < 0 || i >= n || j >= n || mat[i][j] != 1 || vis[i][j]) return;
            vis[i][j] = true;
            dfs(mat, vis, i + 1, j);
            dfs(mat, vis, i - 1, j);
            dfs(mat, vis, i, j + 1);
            dfs(mat, vis, i, j - 1);
            dfs(mat, vis, i + 1, j + 1);
            dfs(mat, vis, i + 1, j - 1);
            dfs(mat, vis, i - 1, j + 1);
            dfs(mat, vis, i - 1, j - 1);
        }
    }

}

//Print all the possible subsets of array which adds up to give a sum.
//Input: array{2, 3, 5, 8, 10}
//       sum=10
//Output: {2, 3, 5}
//       {2, 8}
//       {10}

class prob93{

    public class SubsetSum {
        public static void main(String[] args) {
            int[] arr = {2, 3, 5, 8, 10};
            int target = 10;
            findSubsets(arr, target, 0, "", 0);
        }

        static void findSubsets(int[] arr, int sum, int idx, String subset, int currentSum) {
            if (currentSum == sum) {
                System.out.println("{" + subset.trim() + "}");
                return;
            }
            if (currentSum > sum || idx == arr.length) return;

            // include arr[idx]
            findSubsets(arr, sum, idx + 1, subset + arr[idx] + " ", currentSum + arr[idx]);
            // exclude arr[idx]
            findSubsets(arr, sum, idx + 1, subset, currentSum);
        }
    }

}


//.Print the word with odd letters – PROGRAM
//Sample Output-
//P      P
// R    R
//  O  O
//   G
//  R  R
// A    A
//M      M

class prob94{
    public class OddWordPattern {
        public static void main(String[] args) {
            String word = "PROGRAM";
            int n = word.length();

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (j == i || j == n - i - 1) {
                        System.out.print(word.charAt(i));
                    } else {
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }
        }
    }

}

//Sample Input – Alternate Sorting
//
//
//Input: {1, 2, 3, 4, 5, 6, 7}
//output: {7, 1, 6, 2, 5, 3, 4}


class prob95{
    public class AlternateSorting {
        public static void main(String[] args) {
            int[] arr = {1, 2, 3, 4, 5, 6, 7};
            Arrays.sort(arr);

            int i = 0, j = arr.length - 1;
            while (i <= j) {
                if (i != j) System.out.print(arr[j--] + " ");
                System.out.print(arr[i++] + " ");
            }
        }
    }

}

//11.
//Sample Input-
//2
//Hacker
//Rank
//Sample Output-
//Hce akr
//Rn ak
//2.

class prob96{

    public class EvenOddChars {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt(); // number of words
            sc.nextLine(); // consume newline

            for (int w = 0; w < n; w++) {
                String word = sc.nextLine();
                StringBuilder even = new StringBuilder();
                StringBuilder odd = new StringBuilder();

                for (int i = 0; i < word.length(); i++) {
                    if (i % 2 == 0) even.append(word.charAt(i));
                    else odd.append(word.charAt(i));
                }

                System.out.println(even + " " + odd);
            }
        }
    }

}

//Remove the duplicates in the String.
//Testcase 1:
//Input: Java1234
//Output: Javb1234 (Remove the second ‘a’ as it is duplicated)
//Testcase 2:
//Input: Python1223:
//Output: Python1234 (Replace the second 2 with 3, and replace 3 with 4 as 3 is replaced for the duplicated 2)
//Testcase 3:
//Input: aBuzZ9900
//Output: aBuzC9012
//(Replace the second ‘Z’ with ‘C’ as ‘a’ and ‘B’ are already there in the String. Replace with capital C as the letter to be replaced is capital Z.
// The second 9 turns out to be zero and the zero turns out to ‘1’ and the second zero turns out to ‘2’)


class prob97{

    public class RemoveDuplicates {
        public static void main(String[] args) {
            String input = "aBuzZ9900";
            System.out.println(replaceDuplicates(input));
        }

        public static String replaceDuplicates(String s) {
            Set<Character> seen = new HashSet<>();
            StringBuilder sb = new StringBuilder();

            for (char ch : s.toCharArray()) {
                if (!seen.contains(ch)) {
                    sb.append(ch);
                    seen.add(ch);
                } else {
                    char next = getNextUnique(ch, seen);
                    sb.append(next);
                    seen.add(next);
                }
            }
            return sb.toString();
        }

        private static char getNextUnique(char ch, Set<Character> seen) {
            char next = ch;
            if (Character.isLowerCase(ch)) {
                do { next = (char) ((next - 'a' + 1) % 26 + 'a'); } while (seen.contains(next));
            } else if (Character.isUpperCase(ch)) {
                do { next = (char) ((next - 'A' + 1) % 26 + 'A'); } while (seen.contains(next));
            } else if (Character.isDigit(ch)) {
                do { next = (char) ((next - '0' + 1) % 10 + '0'); } while (seen.contains(next));
            }
            return next;
        }
    }

}

//Print whether the version is upgraded, downgraded or not changed according to the input given.
//example: Input : Version1 4.8.2 Version2 4.8.4 Output: upgraded, Input : Version1 4.0.2 Version2 4.8.4 Output: downgraded

class prob98{
    public class VersionCompare {
        public static void main(String[] args) {
            String v1 = "4.0.2", v2 = "4.8.4";
            System.out.println(compareVersion(v1, v2));
        }

        public static String compareVersion(String v1, String v2) {
            String[] arr1 = v1.split("\\.");
            String[] arr2 = v2.split("\\.");
            int n = Math.max(arr1.length, arr2.length);

            for (int i = 0; i < n; i++) {
                int num1 = i < arr1.length ? Integer.parseInt(arr1[i]) : 0;
                int num2 = i < arr2.length ? Integer.parseInt(arr2[i]) : 0;
                if (num1 < num2) return "upgraded";
                else if (num1 > num2) return "downgraded";
            }
            return "not changed";
        }
    }

}

//Print all possible subsets of the given array whose sum equal to given N.
//example: Input: {1, 2, 3, 4, 5} N=6 Output: {1, 2, 3}, {1, 5}, {2, 4}

class prob99{

    public class SubsetSumN {
        public static void main(String[] args) {
            int[] arr = {1,2,3,4,5};
            int target = 6;
            findSubsets(arr, target, 0, "", 0);
        }

        static void findSubsets(int[] arr, int sum, int idx, String subset, int currentSum) {
            if (currentSum == sum) {
                System.out.println("{" + subset.trim() + "}");
                return;
            }
            if (currentSum > sum || idx == arr.length) return;

            findSubsets(arr, sum, idx + 1, subset + arr[idx] + " ", currentSum + arr[idx]); // include
            findSubsets(arr, sum, idx + 1, subset, currentSum); // exclude
        }
    }

}

//Reverse the words in the given String1 from the first occurrence of String2 in String1 by maintaining white Spaces.
//example: String1 = Input: This is a test String only String2 = st Output: This is a only String test

class prob100{

    public class ReverseAfter {
        public static void main(String[] args) {
            String str1 = "This is a test String only";
            String str2 = "st";
            System.out.println(reverseAfter(str1, str2));
        }

        static String reverseAfter(String str1, String str2) {
            int index = str1.indexOf(str2);
            if (index == -1) return str1;

            String first = str1.substring(0, index);
            String second = str1.substring(index);
            String[] words = second.split(" ");
            Collections.reverse(Arrays.asList(words));

            return first + String.join(" ", words);
        }
    }

}

//calculate Maximum number of chocolates can eat and Number of wrappers left in hand.
//Money: Total money one has to spend.
//Price: price per chocolate.
//wrappers: minimum number of wrappers for exchange choco: number of chocolate for wrappers.
//Max visit: Maximum number of times one can visit the shop.(if zero consider it infinite)
//example: input: Money:40 Price:1 wrappers:3 choco:1 Max visit:1 Output: total chocolate can eat: 53 wrappers left in hand:14

class prob101{

    public class Chocolates {
        public static void main(String[] args) {
            int money = 40, price = 1, wrappersNeeded = 3, chocoPerExchange = 1, maxVisit = 1;

            int totalChoco = 0, wrappers = 0;
            int visit = 0;

            while (money >= price && (maxVisit == 0 || visit < maxVisit)) {
                int bought = money / price;
                totalChoco += bought;
                wrappers += bought;
                money %= price;
                visit++;

                while (wrappers >= wrappersNeeded) {
                    int exchange = (wrappers / wrappersNeeded) * chocoPerExchange;
                    totalChoco += exchange;
                    wrappers = wrappers % wrappersNeeded + exchange;
                }

                if (maxVisit != 0 && visit >= maxVisit) break;
            }

            System.out.println("Total chocolate can eat: " + totalChoco);
            System.out.println("Wrappers left in hand: " + wrappers);
        }
    }

}

//Given a matrix of 2D array of n rows and m coloumns. Print this matrix in ZIG-ZAG fashion as shown in figure.
//Example:
//Input:
//1 2 3
//4 5 6
//7 8 9
//Output:
//1 2 4 7 5 3 6 8 9

class prob102{
    public class ZigZagMatrix {
        public static void main(String[] args) {
            int[][] mat = {
                    {1, 2, 3},
                    {4, 5, 6},
                    {7, 8, 9}
            };
            printZigZag(mat);
        }

        public static void printZigZag(int[][] mat) {
            int n = mat.length;
            int m = mat[0].length;

            for (int d = 0; d <= n + m - 2; d++) {
                if (d % 2 == 0) {
                    // traverse from bottom-left to top-right for even diagonals
                    int row = Math.min(d, n - 1);
                    int col = d - row;
                    while (row >= 0 && col < m) {
                        System.out.print(mat[row][col] + " ");
                        row--;
                        col++;
                    }
                } else {
                    // traverse from top-right to bottom-left for odd diagonals
                    int col = Math.min(d, m - 1);
                    int row = d - col;
                    while (col >= 0 && row < n) {
                        System.out.print(mat[row][col] + " ");
                        row++;
                        col--;
                    }
                }
            }
        }
    }

}

//In MS-Paint, when we take the brush to a pixel and click, the color of the region of that pixel is replaced with a new selected color. Following is the problem statement to do this task.
//Given a 2D screen, location of a pixel in the screen and a color, replace color of the given pixel and all adjacent same colored pixels with the given color.
//Example:
//Input:
//       screen[M][N] = {{1, 1, 1, 1, 1, 1, 1, 1},
//                      {1, 1, 1, 1, 1, 1, 0, 0},
//                      {1, 0, 0, 1, 1, 0, 1, 1},
//                      {1, 2, 2, 2, 2, 0, 1, 0},
//                      {1, 1, 1, 2, 2, 0, 1, 0},
//                      {1, 1, 1, 2, 2, 2, 2, 0},
//                      {1, 1, 1, 1, 1, 2, 1, 1},
//                      {1, 1, 1, 1, 1, 2, 2, 1},
//                      };
//    x = 4, y = 4, newColor = 3
//The values in the given 2D screen indicate colors of the pixels.
//x and y are coordinates of the brush, newColor is the color that
//should replace the previous color on screen[x][y] and all surrounding
//pixels with same color.
//
//Output:
//Screen should be changed to following.
//       screen[M][N] = {{1, 1, 1, 1, 1, 1, 1, 1},
//                      {1, 1, 1, 1, 1, 1, 0, 0},
//                      {1, 0, 0, 1, 1, 0, 1, 1},
//                      {1, 3, 3, 3, 3, 0, 1, 0},
//                      {1, 1, 1, 3, 3, 0, 1, 0},
//                      {1, 1, 1, 3, 3, 3, 3, 0},
//                      {1, 1, 1, 1, 1, 3, 1, 1},
//                      {1, 1, 1, 1, 1, 3, 3, 1},
//                      };


class prob103{
    public class FloodFill {

        // Function to perform flood fill
        public static void floodFill(int[][] screen, int x, int y, int newColor) {
            int oldColor = screen[x][y];
            // If the new color is same as old color, no need to do anything
            if (oldColor == newColor) return;
            fill(screen, x, y, oldColor, newColor);
        }

        // Recursive DFS helper function
        private static void fill(int[][] screen, int x, int y, int oldColor, int newColor) {
            // Check for out-of-bounds
            if (x < 0 || x >= screen.length || y < 0 || y >= screen[0].length) return;
            // Only fill the pixels that have the old color
            if (screen[x][y] != oldColor) return;

            // Replace color
            screen[x][y] = newColor;

            // Recur for all 4 directions (up, down, left, right)
            fill(screen, x + 1, y, oldColor, newColor);
            fill(screen, x - 1, y, oldColor, newColor);
            fill(screen, x, y + 1, oldColor, newColor);
            fill(screen, x, y - 1, oldColor, newColor);
        }

        // Utility function to print the screen
        public static void printScreen(int[][] screen) {
            for (int i = 0; i < screen.length; i++) {
                for (int j = 0; j < screen[0].length; j++) {
                    System.out.print(screen[i][j] + " ");
                }
                System.out.println();
            }
        }

        public static void main(String[] args) {
            int[][] screen = {
                    {1, 1, 1, 1, 1, 1, 1, 1},
                    {1, 1, 1, 1, 1, 1, 0, 0},
                    {1, 0, 0, 1, 1, 0, 1, 1},
                    {1, 2, 2, 2, 2, 0, 1, 0},
                    {1, 1, 1, 2, 2, 0, 1, 0},
                    {1, 1, 1, 2, 2, 2, 2, 0},
                    {1, 1, 1, 1, 1, 2, 1, 1},
                    {1, 1, 1, 1, 1, 2, 2, 1}
            };

            int x = 4, y = 4, newColor = 3;

            System.out.println("Original Screen:");
            printScreen(screen);

            floodFill(screen, x, y, newColor);

            System.out.println("\nScreen after Flood Fill:");
            printScreen(screen);
        }
    }

}

//Replace every element with the greatest element on right side
//Last Updated: 06-05-2019
//Given an array of integers, replace every element with the next greatest element (greatest element on the right side) in the array.
// Since there is no element next to the last element, replace it with -1. For example, if the array is {16, 17, 4, 3, 5, 2},
// then it should be modified to {17, 5, 5, 5, 2, -1}.

class prob104{
    public class GreatestOnRight {

        public static void replaceWithGreatest(int[] arr) {
            int n = arr.length;
            int maxRight = -1; // Last element will be replaced with -1

            for (int i = n - 1; i >= 0; i--) {
                int temp = arr[i];
                arr[i] = maxRight;
                if (temp > maxRight) {
                    maxRight = temp;
                }
            }
        }

        public static void main(String[] args) {
            int[] arr = {16, 17, 4, 3, 5, 2};
            replaceWithGreatest(arr);
            for (int num : arr) {
                System.out.print(num + " ");
            }
        }
    }

}

//Given a Boolean matrix mat[M][N] of size M X N,
// modify it such that if a matrix cell mat[i][j] is 1 then make its adjacent cells as 0.

class prob105{
    public class BooleanMatrix {

        public static void modifyMatrix(int[][] mat) {
            int M = mat.length;
            int N = mat[0].length;
            int[][] copy = new int[M][N];

            // Copy original matrix
            for (int i = 0; i < M; i++) {
                for (int j = 0; j < N; j++) {
                    copy[i][j] = mat[i][j];
                }
            }

            int[] dx = {-1, 1, 0, 0};
            int[] dy = {0, 0, -1, 1};

            for (int i = 0; i < M; i++) {
                for (int j = 0; j < N; j++) {
                    if (mat[i][j] == 1) {
                        for (int k = 0; k < 4; k++) {
                            int ni = i + dx[k];
                            int nj = j + dy[k];
                            if (ni >= 0 && ni < M && nj >= 0 && nj < N) {
                                copy[ni][nj] = 0;
                            }
                        }
                    }
                }
            }

            // Copy back to original matrix
            for (int i = 0; i < M; i++) {
                for (int j = 0; j < N; j++) {
                    mat[i][j] = copy[i][j];
                }
            }
        }

        public static void printMatrix(int[][] mat) {
            for (int[] row : mat) {
                for (int val : row) {
                    System.out.print(val + " ");
                }
                System.out.println();
            }
        }

        public static void main(String[] args) {
            int[][] mat = {
                    {1, 0, 0},
                    {0, 1, 0},
                    {0, 0, 0}
            };

            modifyMatrix(mat);
            printMatrix(mat);
        }
    }

}

//Equilibrium index of an array is an index such that the sum of elements at lower indexes is equal to the sum of
// elements at higher indexes. For example, in an array A:
//Example :
//Input: A[] = {-7, 1, 5, 2, -4, 3, 0}
//Output: 3
//3 is an equilibrium index, because:
//A[0] + A[1] + A[2] = A[4] + A[5] + A[6]
//Input: A[] = {1, 2, 3}
//Output: -1

class prob106{
    public class EquilibriumIndex {

        public static int findEquilibriumIndex(int[] arr) {
            int totalSum = 0;
            for (int num : arr) totalSum += num;

            int leftSum = 0;
            for (int i = 0; i < arr.length; i++) {
                if (leftSum == totalSum - leftSum - arr[i]) {
                    return i;
                }
                leftSum += arr[i];
            }

            return -1; // No equilibrium index
        }

        public static void main(String[] args) {
            int[] arr1 = {-7, 1, 5, 2, -4, 3, 0};
            System.out.println(findEquilibriumIndex(arr1)); // Output: 3

            int[] arr2 = {1, 2, 3};
            System.out.println(findEquilibriumIndex(arr2)); // Output: -1
        }
    }

}