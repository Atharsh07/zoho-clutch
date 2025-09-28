package plus.clutch;
import java.util.*;
public class volume2 {
}

//Write function to find multiplication of 2 numbers using +
//operator You must use minimum possible iterations.
//        Input: 3 , 4
//Output 12


class prob11{
    public static void main(String[] args) {
        System.out.println(multiply(3, 4));
        System.out.println(multiply(-3, 4));
        System.out.println(multiply(5, -7));
        System.out.println(multiply(-6, -8));
    }
    public static int multiply(int a, int b){
        boolean negative = false;
        if(a<0){
            a = -a;
            negative = !negative;
        }
        if (b<0){
            b = -b;
            negative = !negative;
        }
        int smaller = Math.min(a, b);
        int larger = Math.max(a, b);
        int res = 0;
        for(int i = 0; i<smaller; i++){
            res+=larger;
        }
        return negative ? -res : res;
    }
}

//Compiuting value of sin (x)
//Input x = 30 n = 10
//output = 0.5
//Hint : The equation sin(x) = x – x^3 / 3! + x^5 / 5! – ….

class prob12{
    public class SinTaylor {
        /**
         * Compute sin(x) using Taylor series.
         * @param xInDegrees input angle in degrees. If you want radians, pass radians and remove conversion.
         * @param n number of terms in the series (higher n -> higher accuracy)
         * @return approximation of sin(x)
         */
        public static double sinTaylor(double xInDegrees, int n) {
            // convert degrees to radians; if x is already in radians, skip this conversion
            double x = Math.toRadians(xInDegrees);

            // first term (k=0)
            double term = x;
            double sum = term;

            // add next (n-1) terms using recurrence relation
            for (int k = 1; k < n; k++) {
                // term *= - x^2 / ((2k)*(2k+1))
                term = -term * x * x / ( (2.0 * k) * (2.0 * k + 1.0) );
                sum += term;
            }

            return sum;
        }

        public static void main(String[] args) {
            double x = 30; // degrees
            int n = 10;    // terms
            double approx = sinTaylor(x, n);
            System.out.printf("sin(%.6f°) approximated with %d terms = %.10f%n", x, n, approx);
            System.out.printf("Math.sin comparison (radians): %.10f%n", Math.sin(Math.toRadians(x)));
        }
    }
}

//Given sorted array check if two numbers sum in it is a given
//value
//Input
//Array = {1 3 4 8 10 } N = 7
//output
//true

class prob13{
    public class TwoSumSorted {
        public static boolean hasPairWithSum(int[] arr, int target) {
            int left = 0;
            int right = arr.length - 1;

            while (left < right) {
                int sum = arr[left] + arr[right];
                if (sum == target) {
                    return true;
                } else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }
            return false;
        }

        public static void main(String[] args) {
            int[] arr = {1, 3, 4, 8, 10};
            int N = 7;

            System.out.println(hasPairWithSum(arr, N)); // true (3 + 4 = 7)
        }
    }

}

//Given 2 huge numbers as separate digits, store them in array and process them and calculate the sum of 2 numbers and store
// the result in an array and print the sum.
//Input:
//Number of digits:12
//9 2 8 1 3 5 6 7 3 1 1 6
//Number of digits:9
//7 8 4 6 2 1 9 9 7
//Output :
//9 2 8 9 2 0 2 9 5 1 1 3

class prob14{
    public class BigNumberSum {
        public static int[] addNumbers(int[] num1, int[] num2) {
            int n1 = num1.length;
            int n2 = num2.length;
            int maxLen = Math.max(n1, n2);
            int[] result = new int[maxLen + 1];

            int i = n1 - 1;
            int j = n2 - 1;
            int k = maxLen;
            int carry = 0;

            while (i >= 0 || j >= 0 || carry != 0) {
                int digit1 = (i >= 0) ? num1[i] : 0;
                int digit2 = (j >= 0) ? num2[j] : 0;

                int sum = digit1 + digit2 + carry;
                result[k] = sum % 10;
                carry = sum / 10;

                i--;
                j--;
                k--;
            }

            // If the first digit is 0, skip it
            if (result[0] == 0) {
                return Arrays.copyOfRange(result, 1, result.length);
            }
            return result;
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Number of digits in first number: ");
            int n1 = sc.nextInt();
            int[] num1 = new int[n1];
            for (int i = 0; i < n1; i++) {
                num1[i] = sc.nextInt();
            }

            System.out.print("Number of digits in second number: ");
            int n2 = sc.nextInt();
            int[] num2 = new int[n2];
            for (int i = 0; i < n2; i++) {
                num2[i] = sc.nextInt();
            }

            int[] sum = addNumbers(num1, num2);

            System.out.println("Sum:");
            for (int digit : sum) {
                System.out.print(digit + " ");
            }
        }
    }

}

//Write a program to form lines using given set of words. The line formation should follow below rules.
//i) Total characters in a single line excluding the space between the words and the favorite character should not exceed
// the given number.
//ii) Favorite character is case insensitive.
//iii) Words should not be broken up. Complete words alone should be used in a single line. A word should be used in one line only.
//
//
//
//Input : Max char per line = 10
//        Favorite character = 'o'
//        Words : Zoho, Eating, Watching, Pogo
//                Loving, Mango
//Output : Watching Zoho
//         Eating Mango
//         Loving Pogo.

class prob15{

    public class LineFormation {

        // Function to compute the "effective length" of a word, ignoring favorite char
        public static int effectiveLength(String word, char fav) {
            int count = 0;
            for (char c : word.toCharArray()) {
                if (Character.toLowerCase(c) != Character.toLowerCase(fav)) {
                    count++;
                }
            }
            return count;
        }

        public static void formLines(String[] words, int maxLen, char fav) {
            List<String> remaining = new ArrayList<>(Arrays.asList(words));
            List<String> line = new ArrayList<>();

            while (!remaining.isEmpty()) {
                int lineLen = 0;
                line.clear();

                // Iterate through remaining words and try to fit in line
                Iterator<String> it = remaining.iterator();
                while (it.hasNext()) {
                    String word = it.next();
                    int wordLen = effectiveLength(word, fav);
                    if (lineLen + wordLen <= maxLen) {
                        line.add(word);
                        lineLen += wordLen;
                        it.remove(); // word used, remove from remaining
                    }
                }

                // Print the formed line
                System.out.println(String.join(" ", line));
            }
        }

        public static void main(String[] args) {
            int maxCharPerLine = 10;
            char favoriteChar = 'o';
            String[] words = {"Zoho", "Eating", "Watching", "Pogo", "Loving", "Mango"};

            formLines(words, maxCharPerLine, favoriteChar);
        }
    }

}

//Write a program to check if the given words are present in matrix given below.
// The words can be left to right, top to bottom and the diagonals (in top to bottom direction)
//{'P', 'W', 'K', 'C', 'T'},
//            {'B', 'O', 'F', 'A', 'L'},
//            {'O', 'O', 'E', 'R', 'M'},
//            {'X', 'L', 'A', 'T', 'E'},
//            {'A', 'C', 'O', 'T', 'N'}
//POET: Found
//WOOL: Found
//MOUSE: Not Found
//CAMP: Found
//ROAM: Found

class prob16{

    public class WordSearchMatrix {

        // Directions: right, down, diagonal down-right
        static int[][] directions = {
                {0, 1}, // right
                {1, 0}, // down
                {1, 1}  // diagonal down-right
        };

        public static boolean searchWord(char[][] matrix, String word) {
            int rows = matrix.length;
            int cols = matrix[0].length;
            int len = word.length();

            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    for (int[] dir : directions) {
                        int k, r = i, c = j;
                        for (k = 0; k < len; k++) {
                            if (r >= rows || c >= cols || matrix[r][c] != word.charAt(k))
                                break;
                            r += dir[0];
                            c += dir[1];
                        }
                        if (k == len) {
                            return true; // word found
                        }
                    }
                }
            }
            return false; // word not found
        }

        public static void main(String[] args) {
            char[][] matrix = {
                    {'P', 'W', 'K', 'C', 'T'},
                    {'B', 'O', 'F', 'A', 'L'},
                    {'O', 'O', 'E', 'R', 'M'},
                    {'X', 'L', 'A', 'T', 'E'},
                    {'A', 'C', 'O', 'T', 'N'}
            };

            String[] words = {"POET", "WOOL", "MOUSE", "CAMP", "ROAM"};

            for (String word : words) {
                boolean found = searchWord(matrix, word);
                System.out.println(word + ": " + (found ? "Found" : "Not Found"));
            }
        }
    }

}

//Given a string, reverse only vowels in it; leaving rest of the string as it is.
//Input : abcdef
//Output : ebcdaf

class prob17{

    public class ReverseVowels {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter the string: ");
            String str = sc.nextLine();

            String result = reverseVowels(str);
            System.out.println("Output: " + result);
        }

        public static String reverseVowels(String s) {
            Set<Character> vowels = new HashSet<>(
                    Arrays.asList('a', 'e', 'i', 'o', 'u',
                            'A', 'E', 'I', 'O', 'U')
            );

            char[] arr = s.toCharArray();
            int left = 0, right = arr.length - 1;

            while (left < right) {
                // Move left pointer to next vowel
                while (left < right && !vowels.contains(arr[left])) {
                    left++;
                }

                // Move right pointer to previous vowel
                while (left < right && !vowels.contains(arr[right])) {
                    right--;
                }

                // Swap vowels
                if (left < right) {
                    char temp = arr[left];
                    arr[left] = arr[right];
                    arr[right] = temp;
                    left++;
                    right--;
                }
            }

            return new String(arr);
        }
    }

}

//Given an array of numbers and a window of size k. Print the maximum of numbers inside the window for each
// step as the window moves from the beginning of the array.
//  INPUT  :
//
//  Enter the array size  :  8
//  Enter the elements  :  1,3,5,2,1,8,6,9
//  Enter the window size  :  3
//
//  OUTPUT  :
//
//  5 5 5 8 8 9

class prob18{

    public class SlidingWindowMaximum {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            // Input array size
            System.out.print("Enter the array size: ");
            int n = sc.nextInt();
            int[] arr = new int[n];

            // Input array elements
            System.out.print("Enter the elements: ");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            // Input window size
            System.out.print("Enter the window size: ");
            int k = sc.nextInt();

            printMaxInWindow(arr, n, k);
        }

        public static void printMaxInWindow(int[] arr, int n, int k) {
            Deque<Integer> dq = new LinkedList<>(); // stores indices of useful elements

            for (int i = 0; i < n; i++) {
                // Remove indices of elements not in current window
                while (!dq.isEmpty() && dq.peekFirst() <= i - k) {
                    dq.pollFirst();
                }

                // Remove smaller elements as they are useless
                while (!dq.isEmpty() && arr[dq.peekLast()] < arr[i]) {
                    dq.pollLast();
                }

                dq.offerLast(i);

                // Print maximum for the current window
                if (i >= k - 1) {
                    System.out.print(arr[dq.peekFirst()] + " ");
                }
            }
        }
    }

}

//Given an array of numbers and a number k. Print the maximum possible k digit number which can be formed using given numbers.
//  INPUT  :
//
//  Enter the array size  :  4
//  Enter the elements  :  1 4 973 97
//  Enter number of digits  :  3
//
//  OUTPUT  :
//
//  974
//
//  INPUT  :
//
//  Enter the array size  :  6
//  Enter the elements  :  1 4 89 73 9 7
//  Enter number of digits  :  5
//
//  OUTPUT  :
//
//  98973

class prob19{
    public class MaxKDigitNumber {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            // Input array
            System.out.print("Enter the array size: ");
            int n = sc.nextInt();
            int[] arr = new int[n];

            System.out.print("Enter the elements: ");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            // Input number of digits
            System.out.print("Enter number of digits: ");
            int k = sc.nextInt();

            String result = getMaxKDigitNumber(arr, k);
            System.out.println("Output: " + result);
        }

        public static String getMaxKDigitNumber(int[] arr, int k) {
            // Convert numbers to strings for comparison
            String[] strArr = Arrays.stream(arr)
                    .mapToObj(String::valueOf)
                    .toArray(String[]::new);

            // Sort numbers in custom order
            Arrays.sort(strArr, (a, b) -> (b + a).compareTo(a + b));

            // Form number by picking numbers until k digits reached
            StringBuilder sb = new StringBuilder();
            int digitsUsed = 0;
            for (String s : strArr) {
                if (digitsUsed + s.length() <= k) {
                    sb.append(s);
                    digitsUsed += s.length();
                } else if (digitsUsed < k) {
                    sb.append(s.substring(0, k - digitsUsed));
                    break;
                }
            }

            return sb.toString();
        }
    }

}

//Given an array of numbers. Print the numbers without duplication.
// INPUT : Enter the array size : 4
// Enter the elements : 1 1 2 4
// OUTPUT : 1 2 4

class prob20{

    public class RemoveDuplicates {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            // Input array size
            System.out.print("Enter the array size: ");
            int n = sc.nextInt();

            int[] arr = new int[n];
            System.out.print("Enter the elements: ");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            printWithoutDuplicates(arr);
        }

        public static void printWithoutDuplicates(int[] arr) {
            // Using LinkedHashSet to maintain order
            Set<Integer> set = new LinkedHashSet<>();
            for (int num : arr) {
                set.add(num);
            }

            // Print the numbers without duplicates
            for (int num : set) {
                System.out.print(num + " ");
            }
        }
    }

}