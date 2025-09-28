package plus.clutch;
import java.util.*;
public class volume3 {
}

//Given two arrays. Find its union.
//  Input  :
//  Enter size of first array  :  6
//  Enter the elements    :  1 2 3 4 5 3
//  Enter size of second array  :  4
//  Enter the elements    :  1 2 7 5
//  OUTPUT  :
//  1 2 3 4 5 7

class prob21{

    public class UnionOfArrays {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            // First array
            System.out.print("Enter size of first array: ");
            int n1 = sc.nextInt();
            int[] arr1 = new int[n1];
            System.out.print("Enter the elements: ");
            for (int i = 0; i < n1; i++) {
                arr1[i] = sc.nextInt();
            }

            // Second array
            System.out.print("Enter size of second array: ");
            int n2 = sc.nextInt();
            int[] arr2 = new int[n2];
            System.out.print("Enter the elements: ");
            for (int i = 0; i < n2; i++) {
                arr2[i] = sc.nextInt();
            }

            printUnion(arr1, arr2);
        }

        public static void printUnion(int[] arr1, int[] arr2) {
            Set<Integer> set = new LinkedHashSet<>();

            // Add elements from both arrays
            for (int num : arr1) {
                set.add(num);
            }
            for (int num : arr2) {
                set.add(num);
            }

            // Print the union
            for (int num : set) {
                System.out.print(num + " ");
            }
        }
    }

}

//Given an array of positive numbers. Print the numbers which have longest continuous range.
//  Ex.  INPUT  :
//    Enter array size  :  8
//    Enter arryay elements  :  1 3 10 7 9 2 4 6
//    OUTPUT  :
//    1 2 3 4
//  Ex.  INPUT  :
//    Enter array size  :  8
//    Enter arryay elements  :  1 3 9 7 8 2 4 6
//    OUTPUT  :
//    1 2 3 4
//    6 7 8 9

class prob22{
    public class LongestContinuousRange {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            // Input array
            System.out.print("Enter array size: ");
            int n = sc.nextInt();
            int[] arr = new int[n];

            System.out.print("Enter array elements: ");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            printLongestRanges(arr);
        }

        public static void printLongestRanges(int[] arr) {
            Set<Integer> set = new HashSet<>();
            for (int num : arr) {
                set.add(num);
            }

            List<List<Integer>> ranges = new ArrayList<>();
            int maxLen = 0;

            for (int num : arr) {
                if (!set.contains(num - 1)) {
                    List<Integer> range = new ArrayList<>();
                    int current = num;
                    while (set.contains(current)) {
                        range.add(current);
                        current++;
                    }

                    if (range.size() > maxLen) {
                        ranges.clear();
                        ranges.add(range);
                        maxLen = range.size();
                    } else if (range.size() == maxLen) {
                        ranges.add(range);
                    }
                }
            }

            for (List<Integer> range : ranges) {
                for (int num : range) {
                    System.out.print(num + " ");
                }
                System.out.println();
            }
        }
    }

}

//Given a two dimensional array which consists of only 0’s and 1’s. Print the matrix without duplication.
//  Ex.  INPUT  :
//    Enter Row Size    :  4
//    Enter column size  :  3
//    Enter the matrix  :
//    1 0 1
//    1 1 0
//    1 1 1
//    1 0 1
//    OUTPUT  :
//    Unique Matrix  :
//    1 0 1
//    1 1 0
//    1 1 1

class prob23{
    public class UniqueBinaryMatrix {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            // Input row and column sizes
            System.out.print("Enter Row Size: ");
            int rows = sc.nextInt();
            System.out.print("Enter Column Size: ");
            int cols = sc.nextInt();

            int[][] matrix = new int[rows][cols];

            System.out.println("Enter the matrix:");
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    matrix[i][j] = sc.nextInt();
                }
            }

            printUniqueMatrix(matrix, rows, cols);
        }

        public static void printUniqueMatrix(int[][] matrix, int rows, int cols) {
            Set<String> seen = new HashSet<>();
            System.out.println("Unique Matrix:");
            for (int i = 0; i < rows; i++) {
                StringBuilder sb = new StringBuilder();
                for (int j = 0; j < cols; j++) {
                    sb.append(matrix[i][j]).append(" ");
                }
                String rowString = sb.toString().trim();
                if (!seen.contains(rowString)) {
                    System.out.println(rowString);
                    seen.add(rowString);
                }
            }
        }
    }

}

//Print the following pattern
//  Ex.  INPUT  :  5
//
//    OUTPUT  :
//
//            1
//           1 1
//          1 2 1
//         1 3 3 1
//        1 4 6 4 1
//
//  Ex.  INPUT  :  7
//
//    OUTPUT  :
//
//            1
//           1 1
//          1 2 1
//         1 3 3 1
//        1 4 6 4 1
//       1 5 10 10 5 1
//      1 6 15 20 15 6 1
//c(i,j + 1) = c(i,j) * i-j/j+1

class prob24{
    public class PascalTriangle {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter number of rows: ");
            int n = sc.nextInt();

            printPascalTriangle(n);
        }

        public static void printPascalTriangle(int n) {
            for (int i = 0; i < n; i++) {
                // Print leading spaces
                for (int j = 0; j < n - i - 1; j++) {
                    System.out.print(" ");
                }

                int num = 1;
                for (int j = 0; j <= i; j++) {
                    System.out.print(num + " ");
                    num = num * (i - j) / (j + 1); // Compute next number in row
                }
                System.out.println();
            }
        }
    }

}


//Find the second maximum among the given numbers.
//  Ex.  INPUT  :
//
//    Size of Array    :  8
//    Enter the elements  :  2 5 1 6 2 6 7 10
//
//    OUTPUT  :
//
//    7
//
//  Ex.  INPUT  :
//
//    Size of Array    :  4
//    Enter the elements  :  4 1 2 2
//
//    OUTPUT  :
//
//    2
//
//  Ex.  INPUT  :
//
//    Size of Array    :  1
//    Enter the elements  :  1
//
//    OUTPUT  :
//
//    No second maximum

class prob25{

    public class SecondMaximum {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Size of Array: ");
            int n = sc.nextInt();
            int[] arr = new int[n];

            System.out.print("Enter the elements: ");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            findSecondMaximum(arr);
        }

        public static void findSecondMaximum(int[] arr) {
            if (arr.length < 2) {
                System.out.println("No second maximum");
                return;
            }

            Integer max = null;
            Integer secondMax = null;

            for (int num : arr) {
                if (max == null || num > max) {
                    secondMax = max;
                    max = num;
                } else if (num != max && (secondMax == null || num > secondMax)) {
                    secondMax = num;
                }
            }

            if (secondMax == null) {
                System.out.println("No second maximum");
            } else {
                System.out.println(secondMax);
            }
        }
    }

}

//Print the total number of odd and even digits in the given number.
//
//  Ex.  Input  :  1234567
//
//    Output  :  ODD 4
//        EVEN 3

class prob26{
    public class CountOddEvenDigits {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a number: ");
            long num = sc.nextLong();

            int oddCount = 0, evenCount = 0;
            long temp = num;

            // Count digits
            while (temp != 0) {
                int digit = (int)(temp % 10);
                if (digit % 2 == 0) {
                    evenCount++;
                } else {
                    oddCount++;
                }
                temp /= 10;
            }

            System.out.println("ODD " + oddCount);
            System.out.println("EVEN " + evenCount);
        }
    }
}

// 80.Find the maximum of three numbers?
class prob27{

    public class MaxOfThree {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter first number: ");
            int a = sc.nextInt();
            System.out.print("Enter second number: ");
            int b = sc.nextInt();
            System.out.print("Enter third number: ");
            int c = sc.nextInt();

            int max;

            if (a >= b && a >= c) {
                max = a;
            } else if (b >= a && b >= c) {
                max = b;
            } else {
                max = c;
            }

            System.out.println("Maximum number is: " + max);
        }
    }

}

//Insert 0 after consecutive (K times) of 1 is found.
//Example:
//Input:
//Number of bits: 12
//Bits: 1 0 1 1 0 1 1 0 1 1 1 1
//Consecutive K: 2
//
//Output:
//1 0 1 1 0 0 1 1 0 0 1 1 0 1 1 0

class prob28{
    public class InsertZeroAfterConsecutiveOnes {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            // Input number of bits
            System.out.print("Number of bits: ");
            int n = sc.nextInt();

            int[] bits = new int[n];
            System.out.print("Bits: ");
            for (int i = 0; i < n; i++) {
                bits[i] = sc.nextInt();
            }

            // Input consecutive K
            System.out.print("Consecutive K: ");
            int K = sc.nextInt();

            List<Integer> result = new ArrayList<>();
            int count = 0;

            for (int i = 0; i < n; i++) {
                result.add(bits[i]);

                if (bits[i] == 1) {
                    count++;
                    if (count == K) {
                        result.add(0); // Insert 0 after K consecutive 1s
                        count = 0; // Reset count after insertion
                    }
                } else {
                    count = 0; // Reset count if 0 encountered
                }
            }

            // Print result
            for (int bit : result) {
                System.out.print(bit + " ");
            }
        }
    }

}

//NxN matrix will be provided. 0->block, 1->Not a block
//Always starting point is (0,0), Ending point is (N-1,N-1).
//You have to go from starting point to ending point. One valid solution is enough.
//Example:
//
//   Input:
//   N=4
//   1 1 0 0
//   1 0 0 1
//   1 1 1 1
//   0 0 0 1
//   Output:
//   _ 1 0 0
//   _ 0 0 1
//   _ _ _ _
//   0 0 0 _

class prob29{
    public class MazePath {
        static int N;

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter N: ");
            N = sc.nextInt();
            int[][] maze = new int[N][N];

            System.out.println("Enter the matrix:");
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    maze[i][j] = sc.nextInt();
                }
            }

            char[][] path = new char[N][N];
            for (char[] row : path) Arrays.fill(row, '0'); // Default '0' for no path

            if (solveMaze(maze, 0, 0, path)) {
                printPath(path);
            } else {
                System.out.println("No path exists.");
            }
        }

        // Recursive backtracking
        public static boolean solveMaze(int[][] maze, int x, int y, char[][] path) {
            // If reached destination
            if (x == N - 1 && y == N - 1 && maze[x][y] == 1) {
                path[x][y] = '_';
                return true;
            }

            // Check if current position is safe
            if (isSafe(maze, x, y)) {
                path[x][y] = '_'; // Mark path

                // Move Right
                if (solveMaze(maze, x, y + 1, path)) return true;

                // Move Down
                if (solveMaze(maze, x + 1, y, path)) return true;

                path[x][y] = '1'; // Backtrack
            }

            return false;
        }

        public static boolean isSafe(int[][] maze, int x, int y) {
            return (x >= 0 && x < N && y >= 0 && y < N && maze[x][y] == 1);
        }

        public static void printPath(char[][] path) {
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    System.out.print(path[i][j] + " ");
                }
                System.out.println();
            }
        }
    }

}

//Print pattern like this
//Example:
//Input: 1
//Output: 0
//
//Input: 2
//Output:
//0 0
//0 1
//1 0
//1 1
//
//Input: 3
//Output:
//0 0 0
//0 0 1
//0 1 0
//0 1 1
//1 0 0
//1 0 1
//1 1 0
//1 1 1

class prob30{
    public class BinaryPattern {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Input: ");
            int n = sc.nextInt();

            int[] arr = new int[n];
            generateBinary(arr, 0, n);
        }

        // Recursive function to generate all binary combinations
        public static void generateBinary(int[] arr, int index, int n) {
            if (index == n) {
                // Print the current combination
                for (int i = 0; i < n; i++) {
                    System.out.print(arr[i] + " ");
                }
                System.out.println();
                return;
            }

            // Set current index to 0 and recurse
            arr[index] = 0;
            generateBinary(arr, index + 1, n);

            // Set current index to 1 and recurse
            arr[index] = 1;
            generateBinary(arr, index + 1, n);
        }
    }

}



