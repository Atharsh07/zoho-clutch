package plus.clutch;
import java.util.*;

public class volume5 {

}

//form the largest possible number using the array of numbers.
class prob41{

    public class LargestNumber {
        public static void main(String[] args) {
            Integer[] arr = {1, 4, 89, 73, 9, 7};

            Arrays.sort(arr, (a, b) -> (b + "" + a).compareTo(a + "" + b));

            for (int num : arr) System.out.print(num);
        }
    }

}

//lexicographic sorting.

class prob42{

    public class LexSortCustom {
        public static void main(String[] args) {
            String[] arr = {"apple", "banana", "apricot", "cat"};

            // Bubble sort lexicographically
            for (int i = 0; i < arr.length - 1; i++) {
                for (int j = 0; j < arr.length - 1 - i; j++) {
                    if (arr[j].compareTo(arr[j + 1]) > 0) {
                        // Swap
                        String temp = arr[j];
                        arr[j] = arr[j + 1];
                        arr[j + 1] = temp;
                    }
                }
            }

            // Print sorted array
            for (String s : arr) {
                System.out.println(s);
            }
        }
    }


}

//.given a set of numbers, and a digit in each iteration, if the digit exists in any of  the numbers,
// remove its occurrences and ask for the next digit till the list becomes empty.

class prob43{

    public class RemoveDigit {
        public static void main(String[] args) {
            List<Integer> numbers = new ArrayList<>(Arrays.asList(123, 245, 56));
            int[] digits = {2, 5};

            for (int d : digits) {
                for (int i = 0; i < numbers.size(); i++) {
                    String s = numbers.get(i).toString().replaceAll(String.valueOf(d), "");
                    numbers.set(i, s.isEmpty() ? 0 : Integer.parseInt(s));
                }
            }

            System.out.println(numbers);
        }
    }

}

//Check if a number ‘a’ is present in another number ‘b.

class prob44{
    public class NumberInNumber {
        public static void main(String[] args) {
            int a = 23, b = 12345;
            String sB = String.valueOf(b);
            String sA = String.valueOf(a);

            if (sB.contains(sA)) System.out.println("TRUE");
            else System.out.println("FALSE");
        }
    }
}

//Let 1 represent ‘A’, 2 represents ‘B’, etc. Given a digit sequence, count the number of possible decodings of the given digit sequence.
//Examples:
//Input: digits[] = “121”
//Output: 3 // The possible decodings are “ABA”, “AU”, “LA”
//Input: digits[] = “1234” Output: 3
/// / The possible decodings are “ABCD”, “LCD”, “AWD”

class prob45{
    public class DecodeWays {
        public static void main(String[] args) {
            String digits = "121";
            System.out.println(countDecodings(digits));
        }

        public static int countDecodings(String digits) {
            int n = digits.length();
            if (n == 0 || digits.charAt(0) == '0') return 0;

            int[] dp = new int[n + 1];
            dp[0] = 1; // Empty string
            dp[1] = 1; // First digit

            for (int i = 2; i <= n; i++) {
                int oneDigit = Integer.parseInt(digits.substring(i - 1, i));
                int twoDigit = Integer.parseInt(digits.substring(i - 2, i));

                if (oneDigit >= 1 && oneDigit <= 9) dp[i] += dp[i - 1];
                if (twoDigit >= 10 && twoDigit <= 26) dp[i] += dp[i - 2];
            }

            return dp[n];
        }
    }

}

//Print all possible words from phone digits

class prob46{

    public class PhoneWords {
        static String[] mapping = {"", "", "ABC", "DEF", "GHI", "JKL", "MNO", "PQRS", "TUV", "WXYZ"};

        public static void main(String[] args) {
            int[] digits = {2, 3};
            List<String> result = new ArrayList<>();
            generateWords(digits, 0, "", result);
            System.out.println(result);
        }

        public static void generateWords(int[] digits, int index, String current, List<String> result) {
            if (index == digits.length) {
                result.add(current);
                return;
            }
            int digit = digits[index];
            for (char c : mapping[digit].toCharArray()) {
                generateWords(digits, index + 1, current + c, result);
            }
        }
    }

}

//Print longest sequence between same character
//Ex I/p abcccccbba
//O/p 8 (from a to a)
//I/p aaaaaaaa

class prob47{
    public class LongestSameCharSequence {
        public static void main(String[] args) {
            String s = "abcccccbba";
            System.out.println(longestSequence(s));
        }

        public static int longestSequence(String s) {
            int maxLen = 0;
            int n = s.length();

            for (int i = 0; i < n; i++) {
                for (int j = n - 1; j > i; j--) {
                    if (s.charAt(i) == s.charAt(j)) {
                        maxLen = Math.max(maxLen, j - i + 1);
                        break;
                    }
                }
            }
            return maxLen;
        }
    }

}

//sort the array odd numbers in ascending and even numbers in descending.
//I/p 5 8 11 6 2 1 7
//O/p 1 5 7 11 8 6 2

class prob48{

    public class OddEvenSort {
        public static void main(String[] args) {
            int[] arr = {5, 8, 11, 6, 2, 1, 7};

            List<Integer> odd = new ArrayList<>();
            List<Integer> even = new ArrayList<>();

            for (int num : arr) {
                if (num % 2 == 0) even.add(num);
                else odd.add(num);
            }

            Collections.sort(odd); // Ascending
            Collections.sort(even, Collections.reverseOrder()); // Descending

            // Print combined
            for (int num : odd) System.out.print(num + " ");
            for (int num : even) System.out.print(num + " ");
        }
    }

}

//Given two dates, find total number of days between them.
//
//
//
//Input: dt1 = {10, 2, 2014} dt2 = {10, 3, 2015}
//Output: 393
//dt1 represents “10-Feb-2014” and dt2 represents “10-Mar-2015” The difference is 365 + 28
//Input: dt1 = {10, 2, 2000} dt2 = {10, 3, 2000}
//Output: 29
//Note that 2000 is a leap year
//Input: dt1 = {10, 2, 2000} dt2 = {10, 2, 2000}
//Output: 0
//Both dates are same
//Input: dt1 = {1, 2, 2000}; dt2 = {1, 2, 2004};
//Output: 1461
//Number of days is 365*4 + 1

class prob49{

    public class DaysBetweenDates {
        public static void main(String[] args) {
            int[] dt1 = {10, 2, 2014};
            int[] dt2 = {10, 3, 2015};

            System.out.println(daysBetween(dt1, dt2));
        }

        public static int daysBetween(int[] dt1, int[] dt2) {
            int days1 = totalDays(dt1[0], dt1[1], dt1[2]);
            int days2 = totalDays(dt2[0], dt2[1], dt2[2]);

            return Math.abs(days2 - days1);
        }

        // Convert a date to total number of days since 01/01/0000
        public static int totalDays(int d, int m, int y) {
            int days = y * 365 + d;

            // Add days for months
            for (int i = 1; i < m; i++) {
                days += daysInMonth(i, y);
            }

            // Add leap years
            days += countLeapYears(y, m);

            return days;
        }

        // Count leap years before given year
        public static int countLeapYears(int year, int month) {
            if (month <= 2) year--; // If month <= Feb, don't count current year
            return year / 4 - year / 100 + year / 400;
        }

        // Number of days in a month
        public static int daysInMonth(int month, int year) {
            switch (month) {
                case 1: case 3: case 5: case 7:
                case 8: case 10: case 12: return 31;
                case 4: case 6: case 9: case 11: return 30;
                case 2: return isLeap(year) ? 29 : 28;
                default: return 0;
            }
        }

        public static boolean isLeap(int year) {
            return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        }
    }

}

//Given a sentence of string, in that remove the palindrome words and print the remaining.
//Input:
//He did a good deed
//Output:
//He good
//Input:
//Hari speaks malayalam
//Output:
//Hari speaks

class prob50{
    public class RemovePalindromeWords {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter a sentence:");
            String sentence = sc.nextLine();

            String[] words = sentence.split("\\s+");
            for (String word : words) {
                if (!isPalindrome(word.toLowerCase())) {
                    System.out.print(word + " ");
                }
            }
        }

        public static boolean isPalindrome(String s) {
            int i = 0, j = s.length() - 1;
            while (i < j) {
                if (s.charAt(i) != s.charAt(j)) return false;
                i++;
                j--;
            }
            return true;
        }
    }

}