package zoho.medium;
import java.util.*;
public class zoho_program_2 {
    public static void main(String[] args) {
        int[] A = {1,3,5,6,8};
        int target = 7;
        System.out.println(zoho(A, target));
    }

    public static  int zoho(int[] A, int target){
        int low = 0, high = A.length-1;
        while(low<=high){
            int mid = (low+high)/2;
            if(A[mid] == target){
                return mid;
            }else if(A[mid]>target){
                high = mid -1;
            }else{
                low = mid+1;
            }
        }
        return low;
    }
}
//rotate 90 degeree
class GFG {
    static void rotate(int mat[][]) {
        int n = mat.length;


        for(int i = 0; i < n; i++) {
            for(int j = i + 1; j < n; j++) {
                int temp = mat[i][j];
                mat[i][j] = mat[j][i];
                mat[j][i] = temp;
            }
        }


        for(int[] row : mat) {
            int j = 0, k = row.length - 1;
            while(j < k) {
                int temp = row[j];
                row[j] = row[k];
                row[k] = temp;
                j++;     // 🟢
                k--;     // 🟢 decrement k
            }
        }
    }
}
//spiralMatrix travesal
class Solution {
    // Function to return a list of integers denoting spiral traversal of matrix.
    public ArrayList<Integer> spirallyTraverse(int mat[][]) {
        ArrayList<Integer> ans = new ArrayList<>();
        int n = mat.length;
        int m = mat[0].length;
        int left = 0, right = m-1;
        int top = 0, bottom = n-1;

        while(top<=bottom && left<=right){

            for(int i = left; i<=right; i++){
                ans.add(mat[top][i]);
            }
            top++;
            for(int i = top; i<=bottom; i++){
                ans.add(mat[i][right]);
            }
            right--;


            if(top<=bottom){
                for(int i = right; i>=left; i--){
                    ans.add(mat[bottom][i]);
                }
                bottom--;
            }

            if(left<=right){
                for(int i = bottom; i>=top; i--){
                    ans.add(mat[i][left]);
                }
                left++;
            }

        }
        return ans;
    }
}
//squarePattern
class SquarePattern {
    public static void printPattern(int M) {
        int totalRows = 2 * M - 1;

        for (int row = 1; row <= totalRows; row++) {
            int i = row <= M ? row : totalRows - row + 1;
            int[] arr = new int[2 * i - 1];

            // Fill first half with squares
            int val = i;
            arr[0] = val;
            for (int j = 1; j < i; j++) {
                val *= val;
                arr[j] = val;
            }

            // Fill second half with square roots
            for (int j = i; j < 2 * i - 1; j++) {
                val = (int)Math.sqrt(val);
                arr[j] = val;
            }

            // Print leading spaces for center alignment
            int spaces = M - i;
            for (int s = 0; s < spaces; s++) {
                System.out.print("  "); // 2 spaces per indent
            }

            // Print the row
            for (int num : arr) {
                System.out.print(num + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int M = 3;
        printPattern(M);
    }
}
//welcome to pattern only apply for odd
class XpaterrnString{
    public static void printXPattern(String str) {
        int n = str.length();
        if (n % 2 == 0) {
            System.out.println("Works only on odd-length strings");
            return;
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (j == i || j == n - i - 1) {
                    System.out.print(str.charAt(j));
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        printXPattern("welcome");
    }
}
//look and say
class LookAndSay {

    public static String lookAndSay(int n) {
        if (n <= 0) return "";

        String result = "1";

        for (int i = 1; i < n; i++) {
            result = nextSequence(result);
        }

        return result;
    }

    private static String nextSequence(String s) {
        StringBuilder sb = new StringBuilder();
        int count = 1;

        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                count++;
            } else {
                sb.append(count).append(s.charAt(i - 1));
                count = 1;
            }
        }

        sb.append(count).append(s.charAt(s.length() - 1));

        return sb.toString();
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.println(lookAndSay(n));  // Output: 111221
    }
}
//snake pattern
class SnakePattern {
    public static void main(String[] args) {
        int n = 5;
        int num = 1;

        for (int i = 0; i < n; i++) {
            // Print leading spaces for right alignment
            for (int s = 0; s < (n - i - 1); s++) {
                System.out.print("    "); // 4 spaces per indent
            }

            int[] row = new int[n];
            for (int j = 0; j < n; j++) {
                row[j] = num++;
            }

            // Print the row in snake direction
            if (i % 2 == 0) {
                for (int j = 0; j < n; j++) {
                    System.out.printf("%2d ", row[j]);
                }
            } else {
                for (int j = n - 1; j >= 0; j--) {
                    System.out.printf("%2d ", row[j]);
                }
            }

            System.out.println();
        }
    }
}
//latin square
class LatinSquare {
    public static void main(String[] args) {
        int n = 3;
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                char ch = (char)('A' + (row + col) % n);
                System.out.print(ch + " ");
            }
            System.out.println();
        }
    }
}
//spiralmatrix
class SpiralPattern {
    public static void main(String[] args) {
        int n = 5;
        int size = 2 * n - 1;

        for (int i = 1; i < size; i++) {
            for (int j = 1; j < size; j++) {
                int min = Math.min(Math.min(i, j), Math.min(size - i  - 1 , size - j  - 1));
                System.out.print((n - min) + " ");
            }
            System.out.println();
        }
    }
}





