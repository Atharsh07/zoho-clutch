package plus.clutch;

import java.util.Arrays;

public class volume9 {
}
//Find whether the given number is palindrome or not. Don’t use arrays or strings
class prob81{

    public class NumberPalindrome {
        public static void main(String[] args) {
            int n = 12321;
            int original = n, reversed = 0;

            while (n > 0) {
                reversed = reversed * 10 + n % 10;
                n /= 10;
            }

            System.out.println(original == reversed ? "Palindrome" : "Not Palindrome");
        }
    }

}

//Reverse the given string keeping the position of special characters intact

class prob82{
    public class ReverseStringSpecial {
        public static void main(String[] args) {
            String s = "a,b$c";
            char[] arr = s.toCharArray();
            int left = 0, right = arr.length - 1;

            while (left < right) {
                if (!Character.isLetterOrDigit(arr[left])) left++;
                else if (!Character.isLetterOrDigit(arr[right])) right--;
                else {
                    char t = arr[left];
                    arr[left] = arr[right];
                    arr[right] = t;
                    left++; right--;
                }
            }
            System.out.println(new String(arr)); // Output: c,b$a
        }
    }

}

//Find the shortest path from one element to another element in a matrix using right and down moves alone.
// The attached solution uses moves in all directions.

class prob83{
    public class ShortestPathMatrix {
        public static void main(String[] args) {
            int[][] mat = {
                    {1, 1, 1},
                    {1, 1, 1},
                    {1, 1, 1}
            };
            System.out.println("Shortest path length: " + shortestPath(mat, 0, 0, 2, 2));
        }

        public static int shortestPath(int[][] mat, int i, int j, int x, int y) {
            if (i > x || j > y) return Integer.MAX_VALUE;
            if (i == x && j == y) return 1; // reach destination

            int pathRight = shortestPath(mat, i, j + 1, x, y);
            int pathDown = shortestPath(mat, i + 1, j, x, y);

            return 1 + Math.min(pathRight, pathDown);
        }
    }

}

//21.Given N. print the following snake pattern (say N = 4). condition:  must not use arrays ( 1D array  or 2D array like Matrix ).
//1   2   3   4
//8   7   6    5
//9   10  11   12
//16  15  14  13

class prob84{

    public class SnakePattern {
        public static void main(String[] args) {
            int N = 4;
            int num = 1;

            for (int i = 1; i <= N; i++) {
                if (i % 2 != 0) { // left to right
                    for (int j = 1; j <= N; j++) {
                        System.out.print(num + "\t");
                        num++;
                    }
                } else { // right to left
                    int start = num + N - 1;
                    for (int j = 1; j <= N; j++) {
                        System.out.print(start + "\t");
                        start--;
                        num++;
                    }
                }
                System.out.println();
            }
        }
    }

}

//Given N. print the Latin Matrix (say N = 3). condition:  must not use strings(aka character literals),
// arrays (both 1D and 2D), inbuilt functions(like rotate).
//
//
//
// A   B   C
//B   C   A
//C   A   B

class prob85{
    public class LatinMatrix {
        public static void main(String[] args) {
            int N = 3;

            for (int i = 0; i < N; i++) { // row
                for (int j = 0; j < N; j++) { // column
                    char ch = (char) ('A' + (i + j) % N);
                    System.out.print(ch + "\t");
                }
                System.out.println();
            }
        }
    }

}

//Given a number N. find the minimum count of numbers in which N can be represented as a sum of numbers x1, x2, … xn.
// where xi is number whose digits are 0s and 1s.
//example 1)  i/p :  N = 33
//o/p : count = 3.     33( 11 + 11 + 11 )
//some other possibilities of 33 is (11 + 11 + 10 + 1),   (11 + 10 + 10 + 1 + 1 ), (10 + 10 + 10 + 1 + 1 + 1)

class prob86{
    public class MinOnesZerosSum {
        public static void main(String[] args) {
            int N = 33;
            System.out.println("Minimum count: " + minCount(N));
        }

        public static int minCount(int N) {
            int count = 0;
            while (N > 0) {
                int largest = largestBinaryDigitNumber(N);
                N -= largest;
                count++;
            }
            return count;
        }

        // Find the largest number <= N with only digits 0 and 1
        public static int largestBinaryDigitNumber(int N) {
            int num = 0, multiplier = 1, temp = N;

            while (temp > 0) {
                int digit = temp % 10;
                if (digit > 1) digit = 1; // max 1
                num = digit * multiplier + num;
                multiplier *= 10;
                temp /= 10;
            }

            return num;
        }
    }

}

//There is a circular queue of processes. Every time there will be certain no of process skipped and a particular start position.
// Find the safe position.
//Input: Number of process:5
//       Start position:3
//       Skip: 2nd
//Output: 1 will be the safest position
//(Logic: 1 2 3 4 5 starting from 3, 5th process will be skipped
//        1 2 3 4 5 process 2 will be skipped
//        1 2 3 4 5 process 4 will be skipped
//        1 2 3 4 5 process 3 will be skipped, so safest process is 1.

class prob87{

    public class SafePosition {
        public static void main(String[] args) {
            int n = 5;       // number of processes
            int start = 3;   // starting position (1-based)
            int k = 2;       // skip every 2nd process

            int safe = findSafePosition(n, start, k);
            System.out.println("Safest position is: " + safe);
        }

        public static int findSafePosition(int n, int start, int k) {
            int safePos = 0; // safe position for 1 person (0-based)
            for (int i = 2; i <= n; i++) {
                safePos = (safePos + k) % i;
            }

            // Adjust for starting position (1-based)
            safePos = (safePos + start - 1) % n;
            return safePos + 1; // return 1-based position
        }
    }

}


//Given an array of values persons[], each represents the weight of the persons. There will be infinite bikes available.
// Given a value K which represents the maximum weight that a bike accommodates.
// Along with that one more condition, a bike can carry two persons at a time.
// You need to find out the least number of times, the bike trips are made.

class prob88{
    public class BikeTrips {
        public static void main(String[] args) {
            int[] persons = {40, 50, 60, 70, 80};
            int K = 100;

            System.out.println("Minimum bike trips: " + minBikeTrips(persons, K));
        }

        public static int minBikeTrips(int[] persons, int K) {
            Arrays.sort(persons); // sort weights
            int i = 0, j = persons.length - 1;
            int trips = 0;

            while (i <= j) {
                if (persons[i] + persons[j] <= K) i++; // pair lightest + heaviest
                j--; // always take the heaviest
                trips++;
            }

            return trips;
        }
    }

}

//Assume there exists infinite grid, you’re given initial position x, y. Inputs will be movements either L or R or U or D.
// After n inputs, you need to give the current position.
//•	Input:
//•	4 5 //initial position x, y
//•	9 //number of movements
//•	U L R R D D U L R //7 movements
//•	Output:
//5 5

class prob89{

    public class GridMovement {
        public static void main(String[] args) {
            int x = 4, y = 5; // initial position
            String[] moves = {"U", "L", "R", "R", "D", "D", "U", "L", "R"};

            for (String move : moves) {
                switch (move) {
                    case "U": x--; break;
                    case "D": x++; break;
                    case "L": y--; break;
                    case "R": y++; break;
                }
            }

            System.out.println("Current position: " + x + " " + y);
        }
    }

}

//•	Given a matrix NxN, you are initially in the 0, 0 position.
// The matrix is filled with ones and zeros. Value “one” represents the path is available, while “zero” represents the wall.
// You need to find the can you able to reach the (N-1)x(N-1) index in the matrix. You can move only along
// the right and down directions if there’s “one” available.
//•	Input:
//•	5 //N value
//•	1 0 1 0 0
//•	1 1 1 1 1
//•	0 0 0 1 0
//•	1 0 1 1 1
//•	0 1 1 0 1
//•	Output:
//Yes

class prob90{
    public class MatrixPath {
        public static void main(String[] args) {
            int[][] mat = {
                    {1, 0, 1, 0, 0},
                    {1, 1, 1, 1, 1},
                    {0, 0, 0, 1, 0},
                    {1, 0, 1, 1, 1},
                    {0, 1, 1, 0, 1}
            };
            System.out.println(canReach(mat, 0, 0) ? "Yes" : "No");
        }

        public static boolean canReach(int[][] mat, int i, int j) {
            int N = mat.length;
            if (i >= N || j >= N || mat[i][j] == 0) return false;
            if (i == N - 1 && j == N - 1) return true;
            return canReach(mat, i + 1, j) || canReach(mat, i, j + 1);
        }
    }

}