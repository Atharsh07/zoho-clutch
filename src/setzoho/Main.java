package setzoho;
import java.math.BigInteger;
import java.util.*;

public class Main {

}

// Find number of smaller elements to the right
// Input : { 3, 4, 9, 6, 1}
// Output : {1,1,2,1,0}
class Q1{
    public class CountSmallerRight {
        public static int[] countSmallerRight(int[] nums) {
            int n = nums.length;
            int[] result = new int[n];
            for (int i = 0; i < n; i++) {
                int count = 0;
                for (int j = i + 1; j < n; j++) {
                    if (nums[j] < nums[i]) count++;
                }
                result[i] = count;
            }
            return result;
        }

        public static void main(String[] args) {
            int[] arr = {3,4,9,6,1};
            System.out.println(Arrays.toString(countSmallerRight(arr))); // [1,1,2,1,0]
        }
    }
}

//Print the palindromic pairs in given string array
// Input : [ “code” , “edoc” , “da” , “d” ] ,
//Output : [code,edoc]
class Q2{
    public class PalindromePairs {
        public static List<List<String>> findPalindromicPairs(String[] words) {
            List<List<String>> result = new ArrayList<>();
            for (int i = 0; i < words.length; i++) {
                for (int j = 0; j < words.length; j++) {
                    if (i != j) {
                        String combined = words[i] + words[j];
                        if (isPalindrome(combined)) {
                            result.add(Arrays.asList(words[i], words[j]));
                        }
                    }
                }
            }
            return result;
        }

        private static boolean isPalindrome(String s) {
            int l = 0, r = s.length() - 1;
            while (l < r) {
                if (s.charAt(l++) != s.charAt(r--)) return false;
            }
            return true;
        }

        public static void main(String[] args) {
            String[] arr = {"code","edoc","da","d"};
            System.out.println(findPalindromicPairs(arr));
            // [[code, edoc], [edoc, code]]
        }
    }

}

// Given two strings,write a method to decide if one is a permutation of the
// other.
class Q3{
    public class StringPermutation {
        public static boolean isPermutation(String s1, String s2) {
            if (s1.length() != s2.length()) return false;
            int[] count = new int[256];
            for (char c : s1.toCharArray()) count[c]++;
            for (char c : s2.toCharArray()) {
                count[c]--;
                if (count[c] < 0) return false;
            }
            return true;
        }

        public static void main(String[] args) {
            System.out.println(isPermutation("abc","cba")); // true
            System.out.println(isPermutation("abc","abz")); // false
        }
    }

}

//There are three types of edits that can be performed on strings: insert a
//character, remove a character, or replace a character. Given two strings,
//write a function to check if they are one edit (or zero edits) away.
// EXAMPLE
// pale, ple -> true
// pales, pale -> true
// pale, bale -> true
//pale, bake -> false
class Q4{
    public class OneEditAway {
        public static boolean oneEditAway(String first, String second) {
            if (Math.abs(first.length() - second.length()) > 1) return false;

            String s1 = first.length() < second.length() ? first : second;
            String s2 = first.length() < second.length() ? second : first;

            int i = 0, j = 0;
            boolean foundDifference = false;
            while (i < s1.length() && j < s2.length()) {
                if (s1.charAt(i) != s2.charAt(j)) {
                    if (foundDifference) return false;
                    foundDifference = true;
                    if (s1.length() == s2.length()) i++; // replacement
                } else {
                    i++;
                }
                j++;
            }
            return true;
        }

        public static void main(String[] args) {
            System.out.println(oneEditAway("pale","ple"));   // true
            System.out.println(oneEditAway("pales","pale")); // true
            System.out.println(oneEditAway("pale","bale"));  // true
            System.out.println(oneEditAway("pale","bake"));  // false
        }
    }

}

//.Write an algorithm such that if an element in an MxN matrix is 0, its entire
//row and column are set to 0
class Q5{
    public class ZeroMatrix {
        public static void setZeroes(int[][] matrix) {
            int m = matrix.length, n = matrix[0].length;
            boolean[] rows = new boolean[m];
            boolean[] cols = new boolean[n];

            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (matrix[i][j] == 0) {
                        rows[i] = true;
                        cols[j] = true;
                    }
                }
            }

            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (rows[i] || cols[j]) {
                        matrix[i][j] = 0;
                    }
                }
            }
        }

        public static void main(String[] args) {
            int[][] mat = {
                    {1,2,3},
                    {4,0,6},
                    {7,8,9}
            };
            setZeroes(mat);
            for (int[] row : mat) {
                System.out.println(Arrays.toString(row));
            }
            // [1,0,3]
            // [0,0,0]
            // [7,0,9]
        }
    }

}

//Next grater element
//ip :  2, 1, 8, 7, 6, 5
//op : 2,5,1,6,7,8
// Ip : 5, 4 ,3 ,2,1
// op : 5,4,3,2,1
// ip: 1,2,3,4,5
// op : 1,2,3,5,4
// ip: 1, 2, 3, 4, 5, 1
//op: 1, 2, 3, 5, 1, 4
class Q6{
    public class NextPermutation {
        public static void nextPermutation(int[] nums) {
            int n = nums.length;
            // 1. Find first decreasing index from right
            int i = n - 2;
            while (i >= 0 && nums[i] >= nums[i + 1]) i--;

            if (i >= 0) {
                // 2. Find just larger element to swap
                int j = n - 1;
                while (nums[j] <= nums[i]) j--;
                swap(nums, i, j);
            }
            // 3. Reverse suffix
            reverse(nums, i + 1, n - 1);
        }

        private static void swap(int[] arr, int i, int j) {
            int temp = arr[i]; arr[i] = arr[j]; arr[j] = temp;
        }

        private static void reverse(int[] arr, int l, int r) {
            while (l < r) swap(arr, l++, r--);
        }

        public static void main(String[] args) {
            int[] arr = {2,1,8,7,6,5};
            nextPermutation(arr);
            System.out.println(Arrays.toString(arr)); // [2,5,1,6,7,8]
        }
    }

}

//Print all diagonals in this way :
// ip: {{1,2,3},{4,5,6},{7,8,9}}
// op : {9,8,6,7,5,3,4,2,1}
class Q7{
    public class DiagonalPrint {
        public static List<Integer> printDiagonals(int[][] mat) {
            int n = mat.length;
            int m = mat[0].length;
            List<Integer> res = new ArrayList<>();

            // lower-left diagonals (start from last row)
            for (int k = n - 1; k >= 0; k--) {
                int i = k, j = 0;
                while (i < n && j < m) {
                    res.add(mat[i][j]);
                    i++; j++;
                }
            }
            // upper-right diagonals (start from col 1)
            for (int k = 1; k < m; k++) {
                int i = 0, j = k;
                while (i < n && j < m) {
                    res.add(mat[i][j]);
                    i++; j++;
                }
            }
            return res;
        }

        public static void main(String[] args) {
            int[][] mat = {{1,2,3},{4,5,6},{7,8,9}};
            System.out.println(printDiagonals(mat)); // [9,8,6,7,5,3,4,2,1]
        }
    }

}

//Print SubArray window length which sum is max
class Q8{
    public class MaxSubarrayWindow {
        public static int maxSubarrayLength(int[] nums) {
            int maxSum = nums[0], currSum = nums[0];
            int maxLen = 1, currLen = 1;

            for (int i = 1; i < nums.length; i++) {
                if (currSum + nums[i] < nums[i]) {
                    currSum = nums[i];
                    currLen = 1;
                } else {
                    currSum += nums[i];
                    currLen++;
                }

                if (currSum > maxSum) {
                    maxSum = currSum;
                    maxLen = currLen;
                }
            }
            return maxLen;
        }

        public static void main(String[] args) {
            int[] arr = {-2,1,-3,4,-1,2,1,-5,4};
            System.out.println(maxSubarrayLength(arr)); // 4 (subarray [4,-1,2,1])
        }
    }

}

//Move all zeros to left side , with matin the order
// ip: {0,1,0,10,9,0,0,2}
// op: {0,0,0,0,1,10,9,2}
class Q9{
    public class MoveZerosLeft {
        public static void moveZerosLeft(int[] arr) {
            int n = arr.length;
            int j = n - 1;
            // Fill from right with non-zero
            for (int i = n - 1; i >= 0; i--) {
                if (arr[i] != 0) {
                    arr[j--] = arr[i];
                }
            }
            // Fill remaining left with zeros
            while (j >= 0) arr[j--] = 0;
        }

        public static void main(String[] args) {
            int[] arr = {0,1,0,10,9,0,0,2};
            moveZerosLeft(arr);
            System.out.println(Arrays.toString(arr)); // [0,0,0,0,1,10,9,2]
        }
    }

}

//Print Product of given array except that index position value
// Given an integer array nums, return an array answer such that answer[i] is equal to
//the product of all the elements of nums except nums[i].
// The product of any prefix or suffix of nums is guaranteed to fit in a 32-bit integer.
// You must write an algorithm that runs in O(n) time and without using the division
//operation.
// Example 1:
// Input: nums = [1,2,3,4]
// Output: [24,12,8,6]
// Example 2:
// Input: nums = [-1,1,0,-3,3]
// Output: [0,0,9,0,0
class Q10{
    public class ProductExceptSelf {
        public static int[] productExceptSelf(int[] nums) {
            int n = nums.length;
            int[] res = new int[n];
            int prefix = 1;
            for (int i = 0; i < n; i++) {
                res[i] = prefix;
                prefix *= nums[i];
            }
            int suffix = 1;
            for (int i = n - 1; i >= 0; i--) {
                res[i] *= suffix;
                suffix *= nums[i];
            }
            return res;
        }

        public static void main(String[] args) {
            int[] nums1 = {1,2,3,4};
            System.out.println(Arrays.toString(productExceptSelf(nums1))); // [24,12,8,6]
            int[] nums2 = {-1,1,0,-3,3};
            System.out.println(Arrays.toString(productExceptSelf(nums2))); // [0,0,9,0,0]
        }
    }

}

//An sorted array of integers was rotated an unknown number of
//times.
//Given such an array, find the index of the element in the array in
//faster than linear time. If the element doesn't exist in the array,
//return null.
//For example, given the array [13, 18, 25, 2, 8, 10] and the element
//8, return 4 (the index of 8 in the array).
//You can assume all the integers in the array are unique.
class Q11{
    public class SearchInRotated {
        // returns index or null if not found
        public static Integer search(int[] arr, int target) {
            int lo = 0, hi = arr.length - 1;
            while (lo <= hi) {
                int mid = lo + (hi - lo) / 2;
                if (arr[mid] == target) return mid;

                // left half is sorted
                if (arr[lo] <= arr[mid]) {
                    if (target >= arr[lo] && target < arr[mid]) {
                        hi = mid - 1;
                    } else {
                        lo = mid + 1;
                    }
                } else { // right half is sorted
                    if (target > arr[mid] && target <= arr[hi]) {
                        lo = mid + 1;
                    } else {
                        hi = mid - 1;
                    }
                }
            }
            return null;
        }

        public static void main(String[] args) {
            int[] arr = {13, 18, 25, 2, 8, 10};
            System.out.println(search(arr, 8)); // prints 4
            System.out.println(search(arr, 7)); // prints null
        }
    }

}

//Given a multiset of integers, return whether it can be partitioned into
//two subsets whose sums are the same.
//For example, given the multiset {15, 5, 20, 10, 35, 15,
//10}, it would return true, since we can split it up into {15, 5, 10,
//15, 10} and {20, 35}, which both add up to 55.
//Given the multiset {15, 5, 20, 10, 35}, it would return false,
//since we can't split it up into two subsets that add up to the same
//sum
class Q12{
    public class PartitionEqualSubset {
        public static boolean canPartition(int[] nums) {
            int total = 0;
            for (int v : nums) total += v;
            if ((total & 1) == 1) return false;
            int target = total / 2;

            boolean[] dp = new boolean[target + 1];
            dp[0] = true;
            for (int num : nums) {
                for (int s = target; s >= num; s--) {
                    if (dp[s - num]) dp[s] = true;
                }
            }
            return dp[target];
        }

        public static void main(String[] args) {
            int[] a = {15,5,20,10,35,15,10};
            int[] b = {15,5,20,10,35};
            System.out.println(canPartition(a)); // true
            System.out.println(canPartition(b)); // false
        }
    }

}

//There is an N by M matrix of zeroes. Given N and M, write a
//function to count the number of ways of starting at the top-left
//corner and getting to the bottom-right corner. You can only move
//right or down.
//For example, given a 2 by 2 matrix, you should return 2, since there
//are two ways to get to the bottom-right:
//• Right, then down
//• Down, then right
//Given a 5 by 5 matrix, there are 70 ways to get to the bottom-right.
class Q13{
    public class GridPaths {
        // N rows, M cols
        public static BigInteger numberOfPaths(int N, int M) {
            // C(N+M-2, N-1)
            int n = N + M - 2;
            int k = Math.min(N - 1, M - 1);
            BigInteger res = BigInteger.ONE;
            for (int i = 1; i <= k; i++) {
                res = res.multiply(BigInteger.valueOf(n - k + i))
                        .divide(BigInteger.valueOf(i));
            }
            return res;
        }

        public static void main(String[] args) {
            System.out.println(numberOfPaths(2,2)); // 2
            System.out.println(numberOfPaths(5,5)); // 70
            System.out.println(numberOfPaths(10,10)); // large
        }
    }

}

//.Given a 2D matrix of characters and a target word, write a
//function that returns whether the word can be found in the matrix by
//going left-to-right, or up-to-down.
//For example, given the following matrix:
//[['F', 'A', 'C', 'I'],
//['O', 'B', 'Q', 'P'],
//['A', 'N', 'O', 'B'],
//['M', 'A', 'S', 'S']]
//and the target word 'FOAM', you should return true, since it's the
//leftmost column. Similarly, given the target word 'MASS', you should
//return true, since it's the last row.
class Q14{
    public class WordSearchSimple {
        public static boolean existLRorTD(char[][] board, String word) {
            int n = board.length;
            if (n == 0) return false;
            int m = board[0].length;

            // check rows
            for (int i = 0; i < n; i++) {
                StringBuilder sb = new StringBuilder();
                for (int j = 0; j < m; j++) sb.append(board[i][j]);
                if (sb.toString().contains(word)) return true;
            }

            // check columns
            for (int j = 0; j < m; j++) {
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < n; i++) sb.append(board[i][j]);
                if (sb.toString().contains(word)) return true;
            }

            return false;
        }

        public static void main(String[] args) {
            char[][] mat = {
                    {'F','A','C','I'},
                    {'O','B','Q','P'},
                    {'A','N','O','B'},
                    {'M','A','S','S'}
            };
            System.out.println(existLRorTD(mat, "FOAM")); // true
            System.out.println(existLRorTD(mat, "MASS")); // true
            System.out.println(existLRorTD(mat, "FACE")); // false
        }
    }

}

//Given a N by M matrix of numbers, print out the matrix in a
//clockwise spiral.
//For example, given the following matrix:
//[[1,  2,  3,  4,  5],
// [6,  7,  8,  9,  10],
// [11, 12, 13, 14, 15],
// [16, 17, 18, 19, 20]]
class Q15{
    public class SpiralPrint {
        public static List<Integer> spiralOrder(int[][] matrix) {
            List<Integer> res = new ArrayList<>();
            if (matrix == null || matrix.length == 0) return res;
            int top = 0, bottom = matrix.length - 1;
            int left = 0, right = matrix[0].length - 1;

            while (top <= bottom && left <= right) {
                // left -> right along top
                for (int j = left; j <= right; j++) res.add(matrix[top][j]);
                top++;

                // top -> bottom along right
                for (int i = top; i <= bottom; i++) res.add(matrix[i][right]);
                right--;

                if (top <= bottom) {
                    // right -> left along bottom
                    for (int j = right; j >= left; j--) res.add(matrix[bottom][j]);
                    bottom--;
                }

                if (left <= right) {
                    // bottom -> top along left
                    for (int i = bottom; i >= top; i--) res.add(matrix[i][left]);
                    left++;
                }
            }
            return res;
        }

        public static void main(String[] args) {
            int[][] mat = {
                    {1, 2, 3, 4, 5},
                    {6, 7, 8, 9, 10},
                    {11,12,13,14,15},
                    {16,17,18,19,20}
            };
            List<Integer> order = spiralOrder(mat);
            for (int v : order) System.out.print(v + " ");
            // prints: 1 2 3 4 5 10 15 20 19 18 17 16 11 6 7 8 9 14 13 12
        }
    }

}

//You are given an M by N matrix consisting of booleans that
//represents a board. Each True boolean represents a wall. Each False
//boolean represents a tile you can walk on.
//Given this matrix, a start coordinate, and an end coordinate, return the
//minimum number of steps required to reach the end coordinate from
//the start. If there is no possible path, then return null. You can move up,
//left, down, and right. You cannot move through walls. You cannot wrap
//around the edges of the board.
//For example, given the following board:
//[[f, f, f, f],
//[t, t, f, t],
//[f, f, f, f],
//[f, f, f, f]]
//and start = (3, 0) (bottom left) and end = (0, 0) (top left), the minimum
//number of steps required to reach the end is 7, since we would need to
//go through (1, 2) because there is a wall everywhere else on the second
//row.
class Q16{
    class GridPath {
        static class Cell {
            int x, y, dist;
            Cell(int x, int y, int dist) {
                this.x = x; this.y = y; this.dist = dist;
            }
        }

        public static Integer minSteps(boolean[][] board, int sx, int sy, int ex, int ey) {
            int m = board.length, n = board[0].length;
            if (board[sx][sy] || board[ex][ey]) return null;

            boolean[][] visited = new boolean[m][n];
            int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
            Queue<Cell> q = new LinkedList<>();
            q.add(new Cell(sx,sy,0));
            visited[sx][sy] = true;

            while(!q.isEmpty()) {
                Cell cur = q.poll();
                if (cur.x==ex && cur.y==ey) return cur.dist;

                for(int[] d:dirs) {
                    int nx=cur.x+d[0], ny=cur.y+d[1];
                    if(nx>=0 && nx<m && ny>=0 && ny<n && !board[nx][ny] && !visited[nx][ny]) {
                        visited[nx][ny]=true;
                        q.add(new Cell(nx,ny,cur.dist+1));
                    }
                }
            }
            return null;
        }

        public static void main(String[] args){
            boolean[][] board = {
                    {false,false,false,false},
                    {true,true,false,true},
                    {false,false,false,false},
                    {false,false,false,false}
            };
            System.out.println(minSteps(board,3,0,0,0)); // 7
        }
    }
}

//Given a string of round, curly, and square open and closing brackets,
//return whether the brackets are balanced (well-formed).
//For example, given the string "([])[]({})", you should return true.
//Given the string "([)]" or "((()", you should return false.
class Q17{
    class BalancedBrackets {
        public static boolean isBalanced(String s) {
            Stack<Character> stack = new Stack<>();
            Map<Character,Character> map = Map.of(')','(',']','[','}','{');
            for(char c : s.toCharArray()) {
                if(c=='('||c=='['||c=='{') stack.push(c);
                else if(c==')'||c==']'||c=='}') {
                    if(stack.isEmpty() || stack.pop()!=map.get(c)) return false;
                }
            }
            return stack.isEmpty();
        }

        public static void main(String[] args){
            System.out.println(isBalanced("([])[]({})")); // true
            System.out.println(isBalanced("([)]")); // false
        }
    }
}

//.Run-length encoding is a fast and simple method of encoding strings.
//The basic idea is to represent repeated successive characters as a
//single count and character. For example, the string "AAAABBBCCDAA"
//would be encoded as "4A3B2C1D2A".
//Implement run-length encoding and decoding. You can assume the
//string to be encoded have no digits and consists solely of alphabetic
//characters. You can assume the string to be decoded is valid.
class Q18{
    class RunLength {
        public static String encode(String s) {
            if(s==null || s.isEmpty()) return "";
            StringBuilder sb=new StringBuilder();
            int count=1;
            for(int i=1;i<s.length();i++){
                if(s.charAt(i)==s.charAt(i-1)) count++;
                else {
                    sb.append(count).append(s.charAt(i-1));
                    count=1;
                }
            }
            sb.append(count).append(s.charAt(s.length()-1));
            return sb.toString();
        }

        public static String decode(String s){
            StringBuilder sb=new StringBuilder();
            String num="";
            for(char c:s.toCharArray()){
                if(Character.isDigit(c)) num+=c;
                else {
                    int n=Integer.parseInt(num);
                    sb.append(String.valueOf(c).repeat(n));
                    num="";
                }
            }
            return sb.toString();
        }
        public static void main(String[] args){
            String encoded=encode("AAAABBBCCDAA");
            System.out.println(encoded); //4A3B2C1D2A
            System.out.println(decode(encoded)); //AAAABBBCCDAA
        }
    }

}

//You are given an array of non-negative integers that represents a two
//dimensional elevation map where each element is unit-width wall and
//the integer is the height. Suppose it will rain and all spots between two
//walls get filled up.
//Compute how many units of water remain trapped on the map in O(N)
//time and O(1) space.
//For example, given the input [2, 1, 2], we can hold 1 unit of water in the
//middle.
//Given the input [3, 0, 1, 3, 0, 5], we can hold 3 units in the first index, 2 in
//the second, and 3 in the fourth index (we cannot hold 5 since it would
//run off to the left), so we can trap 8 units of water.
class Q19{
    class TrappingWater {
        public static int trap(int[] h){
            int left=0,right=h.length-1;
            int leftMax=0,rightMax=0,water=0;
            while(left<right){
                if(h[left]<h[right]){
                    if(h[left]>=leftMax) leftMax=h[left];
                    else water+=leftMax-h[left];
                    left++;
                } else {
                    if(h[right]>=rightMax) rightMax=h[right];
                    else water+=rightMax-h[right];
                    right--;
                }
            }
            return water;
        }

        public static void main(String[] args){
            System.out.println(trap(new int[]{2,1,2})); //1
            System.out.println(trap(new int[]{3,0,1,3,0,5})); //8
        }
    }

}

//.The edit distance between two strings refers to the minimum number
//of character insertions, deletions, and substitutions required to change
//one string to the other. For example, the edit distance between “kitten”
//and “sitting” is three: substitute the “k” for “s”, substitute the “e” for “i”,
//and append a “g”.
//Given two strings, compute the edit distance between them.
class Q20{
    class EditDistance {
        public static int editDistance(String s1, String s2){
            int m=s1.length(), n=s2.length();
            int[][] dp=new int[m+1][n+1];
            for(int i=0;i<=m;i++) dp[i][0]=i;
            for(int j=0;j<=n;j++) dp[0][j]=j;
            for(int i=1;i<=m;i++){
                for(int j=1;j<=n;j++){
                    if(s1.charAt(i-1)==s2.charAt(j-1)) dp[i][j]=dp[i-1][j-1];
                    else dp[i][j]=1+Math.min(dp[i-1][j-1],Math.min(dp[i-1][j],dp[i][j-1]));
                }
            }
            return dp[m][n];
        }

        public static void main(String[] args){
            System.out.println(editDistance("kitten","sitting")); //3
        }
    }

}

//Given a list of integers S and a target number k, write a function that returns a subset
//of S that adds up to k. If such a subset cannot be made, then return null.
// Integers can appear more than once in the list. You may assume all numbers in the list are
//positive.
// For example, given S = [12, 1, 61, 5, 9, 2] and k = 24, return [12, 9, 2, 1] since it sums up
//to 24.
class Q21{
    class SubsetSum {
        public static List<Integer> subsetSum(List<Integer> nums, int target) {
            List<Integer> result = new ArrayList<>();
            if (backtrack(nums, target, 0, result)) return result;
            return null;
        }

        private static boolean backtrack(List<Integer> nums, int target, int idx, List<Integer> path) {
            if (target == 0) return true;
            if (idx >= nums.size()) return false;

            // include current
            path.add(nums.get(idx));
            if (nums.get(idx) <= target && backtrack(nums, target - nums.get(idx), idx + 1, path))
                return true;
            // exclude
            path.remove(path.size() - 1);
            return backtrack(nums, target, idx + 1, path);
        }

        public static void main(String[] args) {
            List<Integer> S = Arrays.asList(12, 1, 61, 5, 9, 2);
            System.out.println(subsetSum(S, 24)); // [12,9,2,1]
        }
    }

}

//We can determine how "out of order" an array A is by counting the number of
//inversions it has. Two elements A[i] and A[j] form an inversion if A[i] > A[j] but i < j. That is,
//a smaller element appears after a larger element.
// Given an array, count the number of inversions it has. Do this faster than O(N^2) time.
// You may assume each element in the array is distinct.
// For example, a sorted list has zero inversions. The array [2, 4, 1, 3, 5] has three inversions:
//(2, 1), (4, 1), and (4, 3). The array [5, 4, 3, 2, 1] has ten inversions: every distinct pair forms
//an inversion
class Q22{
    class CountInversions {
        public static long countInversions(int[] arr) {
            return mergeSort(arr, 0, arr.length - 1, new int[arr.length]);
        }

        private static long mergeSort(int[] arr, int l, int r, int[] temp) {
            if (l >= r) return 0;
            int m = (l + r) / 2;
            long inv = 0;
            inv += mergeSort(arr, l, m, temp);
            inv += mergeSort(arr, m + 1, r, temp);
            inv += merge(arr, l, m, r, temp);
            return inv;
        }

        private static long merge(int[] arr, int l, int m, int r, int[] temp) {
            int i = l, j = m + 1, k = l;
            long inv = 0;
            while (i <= m && j <= r) {
                if (arr[i] <= arr[j]) temp[k++] = arr[i++];
                else {
                    temp[k++] = arr[j++];
                    inv += (m - i + 1);
                }
            }
            while (i <= m) temp[k++] = arr[i++];
            while (j <= r) temp[k++] = arr[j++];
            for (int x = l; x <= r; x++) arr[x] = temp[x];
            return inv;
        }

        public static void main(String[] args) {
            int[] arr = {2, 4, 1, 3, 5};
            System.out.println(countInversions(arr)); //3
        }
    }

}

//3.Given a string, find the longest palindromic contiguous substring. If there are more than
//one with the maximum length, return any one.
// For example, the longest palindromic substring of "aabcdcb" is "bcdcb". The longest
//palindromic substring of "bananas" is “anana".
class Q23{
    class LongestPalindrome {
        public static String longestPalindrome(String s) {
            if (s==null || s.length()<1) return "";
            int start=0, end=0;
            for (int i=0;i<s.length();i++) {
                int len1 = expand(s,i,i);
                int len2 = expand(s,i,i+1);
                int len = Math.max(len1,len2);
                if (len > end - start) {
                    start = i - (len-1)/2;
                    end = i + len/2;
                }
            }
            return s.substring(start,end+1);
        }

        private static int expand(String s,int l,int r){
            while(l>=0 && r<s.length() && s.charAt(l)==s.charAt(r)){
                l--;r++;
            }
            return r-l-1;
        }

        public static void main(String[] args){
            System.out.println(longestPalindrome("aabcdcb")); //bcdcb
            System.out.println(longestPalindrome("bananas")); //anana
        }
    }

}

//Given a array of numbers representing the stock prices of a company in chronological
//order, write a function that calculates the maximum profit you could have made from
//buying and selling that stock once. You must buy before you can sell it.
// For example, given [9, 11, 8, 5, 7, 10], you should return 5, since you could buy the stock
//at 5 dollars and sell it at 10 dollars
class Q24{
    class MaxProfit {
        public static int maxProfit(int[] prices) {
            int min= Integer.MAX_VALUE, profit=0;
            for(int p:prices){
                min=Math.min(min,p);
                profit=Math.max(profit,p-min);
            }
            return profit;
        }

        public static void main(String[] args){
            int[] arr={9,11,8,5,7,10};
            System.out.println(maxProfit(arr)); //5
        }
    }

}

//. Given an array of numbers, find the maximum sum of any contiguous subarray of the
//array.
// For example, given the array [34, -50, 42, 14, -5, 86], the maximum sum would be 137,
//since we would take elements 42, 14, -5, and 86.
// Given the array [-5, -1, -8, -9], the maximum sum would be 0, since we would not take
//any elements.
// Do this in O(N) time.
class Q25{
    class MaxSubarraySum {
        public static int maxSubarraySum(int[] arr) {
            int maxSoFar=0, maxEndingHere=0;
            for(int x:arr){
                maxEndingHere = Math.max(0,maxEndingHere+x);
                maxSoFar = Math.max(maxSoFar,maxEndingHere);
            }
            return maxSoFar;
        }

        public static void main(String[] args){
            int[] arr={34,-50,42,14,-5,86};
            System.out.println(maxSubarraySum(arr)); //137
            int[] arr2={-5,-1,-8,-9};
            System.out.println(maxSubarraySum(arr2)); //0
        }
    }

}

//Given a list of numbers and a number k, return whether any two numbers
//from the list add up to k.
// For example, given [10, 15, 3, 7] and k of 17, return true since 10 +
//7 is 17.
class Q26{
    public class TwoSum {
        public static boolean hasPairWithSum(int[] arr, int k) {
            HashSet<Integer> seen = new HashSet<>();
            for (int num : arr) {
                int complement = k - num;
                if (seen.contains(complement)) return true;
                seen.add(num);
            }
            return false;
        }

        public static void main(String[] args) {
            int[] arr = {10, 15, 3, 7};
            int k = 17;
            System.out.println(hasPairWithSum(arr, k)); // true
        }
    }
}

//Given an array of integers, return a new array such that each element at
//index i of the new array is the product of all the numbers in the original array
//except the one at i.
class Q27{
    public class ProductExceptSelf {
        public static int[] productExceptSelf(int[] nums) {
            int n = nums.length;
            int[] output = new int[n];
            int prefix = 1;
            for (int i = 0; i < n; i++) {
                output[i] = prefix;
                prefix *= nums[i];
            }
            int suffix = 1;
            for (int i = n - 1; i >= 0; i--) {
                output[i] *= suffix;
                suffix *= nums[i];
            }
            return output;
        }

        public static void main(String[] args) {
            int[] arr = {1, 2, 3, 4, 5};
            int[] res = productExceptSelf(arr);
            for (int x : res) System.out.print(x + " "); // 120 60 40 30 24
        }
    }

}

//Given an array of integers, find the first missing positive integer in linear
//time and constant space. In other words, find the lowest positive integer that
//does not exist in the array. The array can contain duplicates and negative
//numbers as well.
// For example, the input [3, 4, -1, 1] should give 2. The input [1, 2, 0] should
//give 3.
class Q28{
    public class FirstMissingPositive {
        public static int firstMissingPositive(int[] nums) {
            int n = nums.length;
            for (int i = 0; i < n; i++) {
                while (nums[i] > 0 && nums[i] <= n && nums[nums[i]-1] != nums[i]) {
                    int temp = nums[i];
                    nums[i] = nums[temp - 1];
                    nums[temp - 1] = temp;
                }
            }
            for (int i = 0; i < n; i++) {
                if (nums[i] != i + 1) return i + 1;
            }
            return n + 1;
        }

        public static void main(String[] args) {
            int[] arr = {3, 4, -1, 1};
            System.out.println(firstMissingPositive(arr)); // 2
        }
    }

}

//.Given the mapping a = 1, b = 2, ... z = 26, and an encoded message, count
//the number of ways it can be decoded.
// For example, the message '111' would give 3, since it could be decoded as
//'aaa', 'ka', and 'ak'.
// You can assume that the messages are decodable. For example, '001' is not
//allowed.
class Q29{
    public class DecodeWays {
        public static int numDecodings(String s) {
            int n = s.length();
            if (n == 0) return 0;
            int prev = 1, curr = s.charAt(0) != '0' ? 1 : 0;

            for (int i = 1; i < n; i++) {
                int temp = 0;
                if (s.charAt(i) != '0') temp = curr;
                int two = Integer.parseInt(s.substring(i-1, i+1));
                if (two >= 10 && two <= 26) temp += prev;
                prev = curr;
                curr = temp;
            }
            return curr;
        }

        public static void main(String[] args) {
            System.out.println(numDecodings("111")); // 3
        }
    }

}

//.This problem was asked by Airbnb.
// Given a list of integers, write a function that returns the largest sum of non
//adjacent numbers. Numbers can be 0 or negative.
// For example, [2, 4, 6, 2, 5] should return 13, since we pick 2, 6, and 5. [5, 1,
//1, 5] should return 10, since we pick 5 and 5.
// Follow-up: Can you do this in O(N) time and constant space?
class Q30{
    public class MaxNonAdjacentSum {
        public static int maxSum(int[] nums) {
            int incl = 0; // max sum including current
            int excl = 0; // max sum excluding current
            for (int num : nums) {
                int newExcl = Math.max(incl, excl);
                incl = excl + num;
                excl = newExcl;
            }
            return Math.max(incl, excl);
        }

        public static void main(String[] args) {
            int[] arr1 = {2, 4, 6, 2, 5};
            System.out.println(maxSum(arr1)); // 13
            int[] arr2 = {5, 1, 1, 5};
            System.out.println(maxSum(arr2)); // 10
        }
    }

}

// Given an integer k and a string s, find the length of the longest
//substring that contains at most k distinct characters.
//For example, given s = "abcba" and k = 2, the longest substring with
//k distinct characters is “bcb"
class Q31{
    public class LongestKDistinct {
        public static int longestSubstringKDistinct(String s, int k) {
            Map<Character,Integer> freq = new HashMap<>();
            int left = 0, maxLen = 0;

            for (int right = 0; right < s.length(); right++) {
                char c = s.charAt(right);
                freq.put(c, freq.getOrDefault(c, 0) + 1);

                while (freq.size() > k) {
                    char leftChar = s.charAt(left++);
                    freq.put(leftChar, freq.get(leftChar) - 1);
                    if (freq.get(leftChar) == 0) freq.remove(leftChar);
                }
                maxLen = Math.max(maxLen, right - left + 1);
            }
            return maxLen;
        }

        public static void main(String[] args) {
            System.out.println(longestSubstringKDistinct("abcba", 2)); // 3 ("bcb")
        }
    }

}

//Given an array of integers and a number k, where 1 <= k <=
//length of the array, compute the maximum values of each subarray
//of length k.
//For example, given array = [10, 5, 2, 7, 8, 7] and k = 3, we should
//get: [10, 7, 8, 8], since:
//10 = max(10, 5, 2)
//7 = max(5, 2, 7)
//8 = max(2, 7, 8)
//8 = max(7, 8, 7)
//Do this in O(n) time and O(k) space. You can modify the input array
//in-place and you do not need to store the results. You can simply
//print them out as you compute them.
class Q32{
    public class SlidingWindowMax {
        public static void printMaxInWindow(int[] nums, int k) {
            Deque<Integer> dq = new ArrayDeque<>(); // stores indices

            for (int i = 0; i < nums.length; i++) {
                // remove indices out of this window
                while (!dq.isEmpty() && dq.peekFirst() <= i - k)
                    dq.pollFirst();
                // remove smaller elements from the back
                while (!dq.isEmpty() && nums[dq.peekLast()] <= nums[i])
                    dq.pollLast();
                dq.offerLast(i);

                // first index with max at front
                if (i >= k - 1)
                    System.out.print(nums[dq.peekFirst()] + " ");
            }
        }

        public static void main(String[] args) {
            int[] arr = {10,5,2,7,8,7};
            printMaxInWindow(arr,3); // prints: 10 7 8 8
        }
    }

}

//A builder is looking to build a row of N houses that can be of K
//different colors. He has a goal of minimizing cost while ensuring that
//no two neighboring houses are of the same color.
//Given an N by K matrix where the nth row and kth column represents
//the cost to build the nth house with kth color, return the minimum cost
//which achieves this goal.
class Q33{
    public class PaintHouse {
        public static int minCost(int[][] cost) {
            int n = cost.length, k = cost[0].length;
            int[][] dp = new int[n][k];

            // first house costs
            for (int c = 0; c < k; c++) dp[0][c] = cost[0][c];

            for (int i = 1; i < n; i++) {
                for (int c = 0; c < k; c++) {
                    int minPrev = Integer.MAX_VALUE;
                    for (int pc = 0; pc < k; pc++) {
                        if (pc != c) minPrev = Math.min(minPrev, dp[i-1][pc]);
                    }
                    dp[i][c] = cost[i][c] + minPrev;
                }
            }

            int ans = Integer.MAX_VALUE;
            for (int c = 0; c < k; c++) ans = Math.min(ans, dp[n-1][c]);
            return ans;
        }

        public static void main(String[] args) {
            int[][] cost = {{1,5,3},{2,9,4}};
            System.out.println(minCost(cost)); // 5 (house1-color1, house2-color0)
        }
    }

}

//Given an array of time intervals (start, end) for classroom
//lectures (possibly overlapping), find the minimum number of rooms
//required.
//For example, given [(30, 75), (0, 50), (60, 150)], you should return
//2.
class Q34{
    public class MinMeetingRooms {
        public static int minMeetingRooms(int[][] intervals) {
            int n = intervals.length;
            int[] start = new int[n], end = new int[n];
            for (int i = 0; i < n; i++) {
                start[i] = intervals[i][0];
                end[i] = intervals[i][1];
            }
            Arrays.sort(start);
            Arrays.sort(end);

            int rooms = 0, endPtr = 0;
            for (int s : start) {
                if (s < end[endPtr]) rooms++;
                else endPtr++;
            }
            return rooms;
        }

        public static void main(String[] args) {
            int[][] intervals = {{30,75},{0,50},{60,150}};
            System.out.println(minMeetingRooms(intervals)); // 2
        }
    }

}

//Given a dictionary of words and a string made up of those words
//(no spaces), return the original sentence in a list. If there is more
//than one possible reconstruction, return any of them. If there is no
//possible reconstruction, then return null.
//For example, given the set of words 'quick', 'brown', 'the', 'fox', and
//the string "thequickbrownfox", you should return ['the', 'quick',
//'brown', 'fox'].
//Given the set of words 'bed', 'bath', 'bedbath', 'and', 'beyond', and
//the string "bedbathandbeyond", return either ['bed', 'bath', 'and',
//'beyond] or ['bedbath', 'and', 'beyond'].
class Q35{
    public class WordBreakReconstruct {
        public static List<String> wordBreak(String s, Set<String> dict) {
            Map<Integer,List<String>> memo = new HashMap<>();
            return helper(s,0,dict,memo);
        }

        private static List<String> helper(String s,int start,Set<String>dict,Map<Integer,List<String>>memo){
            if (memo.containsKey(start)) return memo.get(start);
            List<String> res = null;
            if (start==s.length()) res=new ArrayList<>();
            for (int end=start+1;end<=s.length();end++){
                String word=s.substring(start,end);
                if(dict.contains(word)){
                    List<String> sub=helper(s,end,dict,memo);
                    if(sub!=null){
                        if(res==null)res=new ArrayList<>();
                        if(sub.isEmpty()) res.add(word);
                        else for(String ss:sub) res.add(word+" "+ss);
                    }
                }
            }
            memo.put(start,res);
            return res;
        }

        public static void main(String[] args){
            Set<String>dict=new HashSet<>(Arrays.asList("quick","brown","the","fox"));
            System.out.println(wordBreak("thequickbrownfox",dict));
            // [the quick brown fox]

            Set<String>dict2=new HashSet<>(Arrays.asList("bed","bath","bedbath","and","beyond"));
            System.out.println(wordBreak("bedbathandbeyond",dict2));
            // [bed bath and beyond, bedbath and beyond]
        }
    }

}

// Compute the running median of a sequence of numbers. That is,
//given a stream of numbers, print out the median of the list so far on
//each new element.
//Recall that the median of an even-numbered list is the average of
//the two middle numbers.
//For example, given the sequence [2, 1, 5, 7, 2, 0, 5], your algorithm
//should print out:
//2
// 1.5
// 2
// 3.5
// 2
// 2
// 2
class Q36{
    public class RunningMedian {
        public static void runningMedian(int[] stream) {
            PriorityQueue<Integer> low = new PriorityQueue<>(Collections.reverseOrder()); // max-heap
            PriorityQueue<Integer> high = new PriorityQueue<>(); // min-heap

            for (int num : stream) {
                if (low.isEmpty() || num <= low.peek()) low.offer(num);
                else high.offer(num);

                // rebalance
                if (low.size() > high.size() + 1) high.offer(low.poll());
                else if (high.size() > low.size()) low.offer(high.poll());

                // compute median
                double median;
                if (low.size() == high.size())
                    median = (low.peek() + high.peek()) / 2.0;
                else median = low.peek();
                System.out.println(median);
            }
        }

        public static void main(String[] args) {
            int[] stream = {2,1,5,7,2,0,5};
            runningMedian(stream);
        }
    }

}

//Given a string, find the palindrome that can be made by inserting the
//fewest number of characters as possible anywhere in the word. If there
//is more than one palindrome of minimum length that can be made,
//return the lexicographically earliest one (the first one alphabetically).
//For example, given the string "race", you should return "ecarace", since
//we can add three letters to it (which is the smallest amount to make a
//palindrome). There are seven other palindromes that can be made from
//"race" by adding three letters, but "ecarace" comes first alphabetically.
//As another example, given the string "google", you should return
//"elgoogle".
class Q37{
    public class MinInsertPalindrome {
        public static String makePalindrome(String s) {
            int n = s.length();
            int[][] dp = new int[n][n];

            // dp[i][j] = min insertions to make s[i..j] palindrome
            for (int len = 2; len <= n; len++) {
                for (int i = 0; i <= n - len; i++) {
                    int j = i + len - 1;
                    if (s.charAt(i) == s.charAt(j))
                        dp[i][j] = dp[i + 1][j - 1];
                    else
                        dp[i][j] = 1 + Math.min(dp[i + 1][j], dp[i][j - 1]);
                }
            }

            // reconstruct lexicographically earliest palindrome
            StringBuilder left = new StringBuilder();
            StringBuilder right = new StringBuilder();
            int i = 0, j = n - 1;
            while (i <= j) {
                if (s.charAt(i) == s.charAt(j)) {
                    left.append(s.charAt(i));
                    if (i != j) right.insert(0, s.charAt(j));
                    i++; j--;
                } else if (dp[i + 1][j] < dp[i][j - 1] ||
                        (dp[i + 1][j] == dp[i][j - 1] && s.charAt(i) <= s.charAt(j))) {
                    // insert s[i] at the end
                    left.append(s.charAt(i));
                    right.insert(0, s.charAt(i));
                    i++;
                } else {
                    // insert s[j] at the start
                    left.append(s.charAt(j));
                    right.insert(0, s.charAt(j));
                    j--;
                }
            }
            return left.toString() + right.toString();
        }

        public static void main(String[] args) {
            System.out.println(makePalindrome("race"));   // ecarace
            System.out.println(makePalindrome("google")); // elgoogle
        }
    }

}

//Given an array of strictly the characters 'R', 'G', and 'B', segregate the
//values of the array so that all the Rs come first, the Gs come second,
//and the Bs come last. You can only swap elements of the array.
//Do this in linear time and in-place.
//For example, given the array ['G', 'B', 'R', 'R', 'B', 'R', 'G'], it should
//become ['R', 'R', 'R', 'G', 'G', 'B', 'B'].
class Q38{
    public class SortRGB {
        public static void sortRGB(char[] arr) {
            int low = 0, mid = 0, high = arr.length - 1;
            while (mid <= high) {
                if (arr[mid] == 'R') {
                    swap(arr, low++, mid++);
                } else if (arr[mid] == 'G') {
                    mid++;
                } else { // 'B'
                    swap(arr, mid, high--);
                }
            }
        }
        private static void swap(char[] arr, int i, int j) {
            char tmp = arr[i]; arr[i] = arr[j]; arr[j] = tmp;
        }

        public static void main(String[] args) {
            char[] arr = {'G','B','R','R','B','R','G'};
            sortRGB(arr);
            System.out.println(Arrays.toString(arr)); // [R, R, R, G, G, B, B]
        }
    }

}

//The power set of a set is the set of all its subsets. Write a function
//that, given a set, generates its power set.
//For example, given the set {1, 2, 3}, it should return {{}, {1}, {2}, {3}, {1,
//2}, {1, 3}, {2, 3}, {1, 2, 3}}
class Q39{
    public class PowerSet {
        public static List<List<Integer>> powerSet(int[] nums) {
            List<List<Integer>> res = new ArrayList<>();
            backtrack(res, new ArrayList<>(), nums, 0);
            return res;
        }
        private static void backtrack(List<List<Integer>> res, List<Integer> temp, int[] nums, int start) {
            res.add(new ArrayList<>(temp));
            for (int i = start; i < nums.length; i++) {
                temp.add(nums[i]);
                backtrack(res, temp, nums, i + 1);
                temp.remove(temp.size() - 1);
            }
        }

        public static void main(String[] args) {
            int[] set = {1,2,3};
            System.out.println(powerSet(set));
        }
    }

}

//Given an array of integers where every integer occurs three times
//except for one integer, which only occurs once, find and return the non
//duplicated integer.
//For example, given [6, 1, 3, 3, 3, 6, 6], return 1. Given [13, 19, 13, 13],
//return 19.
class Q40{
    public class SingleNumberThrice {
        public static int singleNumber(int[] nums) {
            int ones = 0, twos = 0;
            for (int n : nums) {
                ones = (ones ^ n) & ~twos;
                twos = (twos ^ n) & ~ones;
            }
            return ones;
        }

        public static void main(String[] args) {
            int[] arr1 = {6,1,3,3,3,6,6};
            System.out.println(singleNumber(arr1)); // 1
            int[] arr2 = {13,19,13,13};
            System.out.println(singleNumber(arr2)); // 19
        }
    }

}