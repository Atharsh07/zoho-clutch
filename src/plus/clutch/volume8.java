package plus.clutch;
import java.util.*;

public class volume8 {
}

//Given a 5X5 chess board as input. 9 knights are placed in the board. Print whether the configuration valid or Invalid.

class prob71 {
    public static void main(String[] args) {
        int[][] board = new int[5][5]; // 1 = knight, 0 = empty
        // Fill board with 9 knights as input
        // Example: board[i][j] = 1;

        boolean valid = true;
        int[][] moves = {{-2,-1},{-1,-2},{-2,1},{-1,2},{1,-2},{2,-1},{1,2},{2,1}};

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (board[i][j] == 1) {
                    for (int[] m : moves) {
                        int ni = i + m[0], nj = j + m[1];
                        if (ni >= 0 && ni < 5 && nj >= 0 && nj < 5 && board[ni][nj] == 1) {
                            valid = false;
                        }
                    }
                }
            }
        }
        System.out.println(valid ? "Valid" : "Invalid");
    }
}

//Given a number, print all the code that can be formed with z={a=1, .., z=26}.
//
//
//
//1123
//{1, 1, 2, 3} = aabc
//{11, 2, 3} = kbc
//{1, 1, 23} = aaw
//{11, 23} = kw

class prob72{
    public class NumberToCodes {
        public static void main(String[] args) {
            String digits = "1123";
            List<String> result = new ArrayList<>();
            decode(digits, "", result);
            System.out.println(result);
        }

        public static void decode(String digits, String path, List<String> result) {
            if (digits.isEmpty()) {
                result.add(path);
                return;
            }

            // Single digit
            int num = digits.charAt(0) - '0';
            if (num >= 1 && num <= 9) decode(digits.substring(1), path + (char)('a' + num - 1), result);

            // Two digits
            if (digits.length() >= 2) {
                int num2 = Integer.parseInt(digits.substring(0, 2));
                if (num2 >= 10 && num2 <= 26) decode(digits.substring(2), path + (char)('a' + num2 - 1), result);
            }
        }
    }

}

//41.Given a String with or without special characters find if it is Palindrome or Not..
// No splitting of array must be done or No additional spaces must be used for storing the array..
//Eg: RACE CAR
//Eg: I DID, DID I ?

class prob73{
    public class PalindromeCheck {
        public static void main(String[] args) {
            String s1 = "RACE CAR";
            String s2 = "I DID, DID I ?";

            System.out.println(isPalindrome(s1) ? "Palindrome" : "Not Palindrome");
            System.out.println(isPalindrome(s2) ? "Palindrome" : "Not Palindrome");
        }

        public static boolean isPalindrome(String s) {
            int i = 0, j = s.length() - 1;
            while (i < j) {
                while (i < j && !Character.isLetterOrDigit(s.charAt(i))) i++;
                while (i < j && !Character.isLetterOrDigit(s.charAt(j))) j--;
                if (Character.toLowerCase(s.charAt(i)) != Character.toLowerCase(s.charAt(j))) return false;
                i++; j--;
            }
            return true;
        }
    }

}

//Pangram Checking
//Check whether all english alphabets are present in the given sentence or not
//I/P: abc defGhi JklmnOP QRStuv wxyz
//O/P: True
//I/P: abc defGhi JklmnOP QRStuv
//O/P: False

class prob74{
    public class PangramCheck {
        public static void main(String[] args) {
            String s1 = "abc defGhi JklmnOP QRStuv wxyz";
            String s2 = "abc defGhi JklmnOP QRStuv";

            System.out.println(isPangram(s1)); // true
            System.out.println(isPangram(s2)); // false
        }

        public static boolean isPangram(String s) {
            s = s.toLowerCase();
            Set<Character> letters = new HashSet<>();
            for (char c : s.toCharArray()) {
                if (c >= 'a' && c <= 'z') letters.add(c);
            }
            return letters.size() == 26;
        }
    }

}

//Password Strength
//Find the strength of the given password string based on the conditions
//Four rules were given based on the type and no. of characters in the string.
//Weak – only Rule 1 is satisfied or Rule 1 is not satisfied
//Medium – Two rules are satisfied
//Good – Three rules satisfied
//Strong – All Four rules satisfied
//I/P: Qw!1        O/P: Weak
//I/P: Qwertyuiop      O/P: Medium
//I/P: QwertY123       O/P: Good
//I/P: Qwerty@123    O/P: Strong

class prob75{
    public class PasswordStrength {
        public static void main(String[] args) {
            System.out.println(getStrength("Qw!1"));       // Weak
            System.out.println(getStrength("Qwertyuiop")); // Medium
            System.out.println(getStrength("QwertY123"));  // Good
            System.out.println(getStrength("Qwerty@123")); // Strong
        }

        public static String getStrength(String s) {
            int rules = 0;

            if (s.matches(".*[a-z].*")) rules++;       // Rule 1: lowercase
            if (s.matches(".*[A-Z].*")) rules++;       // Rule 2: uppercase
            if (s.matches(".*[0-9].*")) rules++;       // Rule 3: digits
            if (s.matches(".*[!@#$%^&*(),.?\":{}|<>].*")) rules++; // Rule 4: special chars

            switch (rules) {
                case 0:
                case 1: return "Weak";
                case 2: return "Medium";
                case 3: return "Good";
                case 4: return "Strong";
            }
            return "Weak";
        }
    }

}

//First Occurrences
//Given two strings, find the first occurrence of all characters of second string in the first string and
//print the characters between the least and the highest index
//I/P: ZOHOCORPORATION PORT
//O/P: OHOCORPORAT
//Explanation: The index of P in first string is 7, O is 1, R is 6 and T is 11. The largest range is 1 – 11.
//So print the characters of the first string in this inex range i.e. OHOCORPORAT

class prob76{
    public class FirstOccurrenceRange {
        public static void main(String[] args) {
            String str1 = "ZOHOCORPORATION";
            String str2 = "PORT";

            System.out.println(getRange(str1, str2)); // OHOCORPORAT
        }

        public static String getRange(String str1, String str2) {
            int minIndex = str1.length();
            int maxIndex = -1;

            for (char c : str2.toCharArray()) {
                int idx = str1.indexOf(c);
                if (idx != -1) {
                    minIndex = Math.min(minIndex, idx);
                    maxIndex = Math.max(maxIndex, idx);
                }
            }

            if (minIndex <= maxIndex) return str1.substring(minIndex, maxIndex + 1);
            return "";
        }
    }

}

//Matrix Diagonal sum
//Given a matrix print the largest of the sums of the two triangles split by diagonal from top right to bottom left
//I/P:
//3 3
//1 2 3
//4 5 6
//7 8 9
//O/P: 38

class prob77{
    public class DiagonalSum {
        public static void main(String[] args) {
            int[][] mat = {
                    {1, 2, 3},
                    {4, 5, 6},
                    {7, 8, 9}
            };

            System.out.println(maxTriangleSum(mat)); // 38
        }

        public static int maxTriangleSum(int[][] mat) {
            int n = mat.length, sum1 = 0, sum2 = 0;

            // Top-right to bottom-left diagonal: i + j == n - 1
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < mat[0].length; j++) {
                    if (i + j <= n - 1) sum1 += mat[i][j]; // above or on diagonal
                    if (i + j >= n - 1) sum2 += mat[i][j]; // below or on diagonal
                }
            }

            return Math.max(sum1, sum2);
        }
    }

}

//Finding all permutations of a string. ( backtracking approach ).

class prob78{
    public class StringPermutations {
        public static void main(String[] args) {
            String str = "ABC";
            permute(str.toCharArray(), 0);
        }

        public static void permute(char[] arr, int index) {
            if (index == arr.length) {
                System.out.println(new String(arr));
                return;
            }
            for (int i = index; i < arr.length; i++) {
                swap(arr, i, index);
                permute(arr, index + 1);
                swap(arr, i, index); // backtrack
            }
        }

        public static void swap(char[] arr, int i, int j) {
            char t = arr[i];
            arr[i] = arr[j];
            arr[j] = t;
        }
    }

}

//Given an array of integers, write a program to re-arrange the array in the given form.
//1st_largest, 1st_smallest, 2nd_largest, 2nd_smallest, 3rd_largest ……. etc.

class prob79{
    public class RearrangeArray {
        public static void main(String[] args) {
            int[] arr = {4, 1, 7, 2, 9, 6};
            Arrays.sort(arr);
            int n = arr.length;
            int[] result = new int[n];
            int left = 0, right = n - 1, idx = 0;

            while (left <= right) {
                if (idx < n) result[idx++] = arr[right--]; // largest
                if (idx < n) result[idx++] = arr[left++];  // smallest
            }

            System.out.println(Arrays.toString(result));
        }
    }

}

//Sort the given elements in decending order based on the number of factors of each element – Solution 1

class prob80{

    public class SortByFactors {
        public static void main(String[] args) {
            Integer[] arr = {6, 8, 9, 12}; // Integer[] instead of int[]

            Arrays.sort(arr, (a, b) -> countFactors(b) - countFactors(a));

            System.out.println(Arrays.toString(arr));
        }

        public static int countFactors(int n) {
            int count = 0;
            for (int i = 1; i <= n; i++) if (n % i == 0) count++;
            return count;
        }
    }



}

