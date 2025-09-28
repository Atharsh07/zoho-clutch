package zoho.medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.*;
public class Dp_promblmes {
}

//WildCard pattern matching
class wildCardPatternMatching{
    public static void main(String[] args) {
        String txt = "baaabab";
        String pat = "*****ba*****ab";
        System.out.println(isMatch(txt, pat));
    }
    public static boolean isMatch(String txt, String pat) {
        int n = pat.length();
        int m = txt.length();
        boolean[][] dp = new boolean[n][m];

        for(boolean[] i : dp){
            Arrays.fill(i, false);
        }

        return f(n-1,m-1,pat,txt, dp);
    }
    public static boolean f(int i, int j, String pat, String txt, boolean[][] dp){
        if(i < 0 && j < 0) return true;
        if(i < 0 && j>=0) return false;
        if(j<0 && i>=0) {
            for(int k = 0; k<=i; k++) {
                if(pat.charAt(k) != '*') {
                    return false;
                }
            }
            return true;
        }

        if(dp[i][j] != false) return dp[i][j];

        if(pat.charAt(i) == txt.charAt(j) || pat.charAt(i) == '?') {
            return dp[i][j] = f(i-1,j-1,pat,txt, dp);
        }
        if(pat.charAt(i) == '*') {
            return dp[i][j] = f(i-1, j, pat, txt, dp) || f(i,j-1,pat,txt, dp);
        }
        return false;
    }
}
//generate parentheise
class generate_parentheise{
    public List<String> generateParenthesis(int n) {
        List<String> output = new ArrayList<>();
        backtrack(output, "", 0, 0, n);
        return output;
    }
    public void backtrack(List<String> output, String curr_String, int open, int close, int max){
        if(curr_String.length() == max*2){
            output.add(curr_String);
            return;
        }
        if(open<max)  backtrack(output, curr_String + "(" ,  open+1 , close, max);
        if(close < open)  backtrack(output, curr_String + ")", open, close + 1, max);
    }
}
//Unique Paths
class Unique_Paths{

    int f(int i, int j, int[][] dp){
        if(i == 0 && j ==0){
            return 1;
        }
        if(i < 0 || j < 0){
            return 0;
        }
        if(dp[i][j] != -1) return dp[i][j];
        int up = f(i-1,j,dp);
        int left = f(i, j-1,dp);

        return dp[i][j] = up+left;
    }

}
//coin Change
class coinChange{
    public static void main(String[] args) {
        int[] coins = {1, 2, 3};
        int target = 4;
        System.out.println(count(coins, target));
    }
    public static int count(int[] coins, int sum){
        int n = coins.length;
        Integer[][] dp = new Integer[n][sum+1];
        return f(n-1,sum,coins,dp);
    }
    public static int f(int n, int sum, int[] coins, Integer[][] dp){
        if(n == 0) return (sum % coins[0] == 0) ? 1 : 0;
        if(dp[n][sum] != null) return dp[n][sum];
        int notTake = f(n-1,sum,coins,dp);
        int take = 0;

        if(coins[n] <= sum){
            take = f(n, sum - coins[n], coins, dp);
        }

        return dp[n][sum] = notTake + take;
    }
}
//Permutations of a String
class PermutaionOfString{
    static ArrayList<Integer> ans;
    public static void main(String[] args) {
        String s = "ABC";
        System.out.println(findPermutation(s));
    }
    public static ArrayList<String> findPermutation(String s) {
        ArrayList<String> result = new ArrayList<>();
        permute(s.toCharArray(), 0, result);
        return result;
    }
    private static void permute(char[] arr, int index, ArrayList<String> result) {
        if (index == arr.length) {
            result.add(new String(arr));
            return;
        }

        Set<Character> visited = new HashSet<>();
        for (int i = index; i < arr.length; i++) {
            if (visited.contains(arr[i])) continue;
            visited.add(arr[i]);

            swap(arr, index, i);
            permute(arr, index + 1, result);
            swap(arr, index, i);
        }
    }
    private static void swap(char[] arr, int i, int j) {
        if (i != j) {
            char temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }
}
//totalDecodingmessages
class DecodingMessages {
    public int countWays(String digits) {
        if (digits == null || digits.length() == 0) return 0;
        Map<Integer, Integer> memo = new HashMap<>();
        return helper(digits, 0, memo);
    }
    private static int helper(String s, int index, Map<Integer, Integer> memo){
        if (index == s.length()) return 1;
        if (s.charAt(index) == '0') return 0;

        if (memo.containsKey(index)) return memo.get(index);

        int ways = helper(s, index + 1, memo);


        if (index + 1 < s.length()) {
            int num = Integer.parseInt(s.substring(index, index + 2));
            if (num <= 26) {
                ways += helper(s, index + 2, memo);
            }
        }

        memo.put(index, ways);
        return ways;
    }
}
//wordBreak
class WordBreak {
    public boolean wordBreak(String s, String[] dictionary) {
        Set<String> dict = new HashSet<>(Arrays.asList(dictionary));
        Map<Integer, Boolean> memo = new HashMap<>();
        return canBreak(0, s, dict, memo);
    }

    private boolean canBreak(int start, String s, Set<String> dict, Map<Integer, Boolean> memo) {
        if (start == s.length()) return true;
        if (memo.containsKey(start)) return memo.get(start);

        for (int end = start + 1; end <= s.length(); end++) {
            String word = s.substring(start, end);
            if (dict.contains(word) && canBreak(end, s, dict, memo)) {
                memo.put(start, true);
                return true;
            }
        }

        memo.put(start, false);
        return false;
    }
}


//longest common subsequence

class LCSUbtring{
    public static void main(String[] args) {

    }
}


class LCS{
    public static void main(String[] args) {
        String a = "sea";
        String b = "eat";
        int diff = f(a,b, a.length(), b.length());
        int sum = (a.length() - diff) + (b.length() - diff);
        System.out.println(sum);
    }
    public static int f(String a, String b, int n, int m){
        int[][] dp = new int[n+1][m+1];
        for(int i = 0; i<=n; i++){
            dp[i][0] = 0;
        }
        for(int i = 0; i<=m; i++){
            dp[0][i] = 0;
        }
        for(int i = 1; i<=n; i++){
            for(int j = 1; j<=m; j++){
                if(a.charAt(i-1) == b.charAt(j-1)){
                    dp[i][j] = 1 + dp[i-1][j-1];
                }else{
                    dp[i][j] = Math.max(dp[i][j-1], dp[i-1][j]);
                }
            }
        }
        return dp[n][m];
    }
}
class MinInsertionTomakePalindrome{
    public static void main(String[] args) {
        String a = "leetcode";
        StringBuilder b = new StringBuilder();
        for(char ch : a.toCharArray()){
            b.append(ch);
        }
        b.reverse();
        System.out.println(a.length() - f(a,b.toString(), a.length(), b.length()));
    }
    public static int f(String a, String b, int n, int m){
        int[][] dp = new int[n+1][m+1];
        for(int i = 0; i<=n; i++){
            dp[i][0] = 0;
        }
        for(int i = 0; i<=m; i++){
            dp[0][i] = 0;
        }
        for(int i = 1; i<=n; i++){
            for(int j = 1; j<=m; j++){
                if(a.charAt(i-1) == b.charAt(j-1)){
                    dp[i][j] = 1 + dp[i-1][j-1];
                }else{
                    dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
                }
            }
        }
        return dp[n][m];
    }
}
class LogestPlaidroomeSubsequence {
    public int longestPalindromeSubseq(String s) {
        StringBuilder b = new StringBuilder();
        for(char a : s.toCharArray()){
            b.append(a);
        }
        b.reverse();
        int m = s.length();
        int n = b.length();
        return Lcs(s,b.toString(),m,n);
    }
    public static int Lcs(String x, String y, int m, int n){
        int[][] dp = new int[m+1][n+1];
        for(int i = 0; i<=m; i++){
            dp[i][0] = 0;
        }
        for(int i = 0; i<=n; i++){
            dp[0][i] = 0;
        }

        for(int i = 1; i<=m; i++){
            for(int j =1 ; j<=n; j++){
                if(x.charAt(i-1) == y.charAt(j-1)){
                    dp[i][j] = 1 + dp[i-1][j-1];
                }else{
                    dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
                }
            }
        }
        return dp[m][n];
    }
}
class LCSubstring{
    public static void main(String[] args) {
        String a = "GeeksforGeeks";
        String b = "GeeksQuiz";
        System.out.println(f(a,b,a.length(),b.length()));
    }
    public static int f(String a, String b, int n, int m){
        int[][] dp = new int[n+1][m+1];
        int res = 0;
        for(int i = 1; i<=n; i++){
            for(int j = 1; j<=m; j++){
                if(a.charAt(i-1) == b.charAt(j-1)){
                    dp[i][j] = 1 + dp[i-1][j-1];
                    res = Math.max(dp[i][j], res);
                }else{
                    dp[i][j]=0;
                }
            }
        }
        return res;
    }
}


//notdpbutseems  longestPalindromicSubstring
class LPSubtring{
    public static void main(String[] args) {
        String a = "babad";
        System.out.println(longestPalindrome(a));
    }
    public static String longestPalindrome(String s){
        if(s == null || s.isEmpty()) return "";
        int start = 0 , end  = 0;
        for(int i = 0; i<s.length(); i++){
            //odd len
            int left = i, right = i;
            while(left>=0 && right<s.length() && s.charAt(left) == s.charAt(right)){
                if(right-left+1 > end-start+1){
                    start = left;
                    end = right;
                }
                left--;
                right++;
            }
            //eve len
            left = i;
            right = i+1;
            while(left>=0 && right<s.length() && s.charAt(left) == s.charAt(right)) {
                if (right - left + 1 > end - start + 1) {
                    start = left;
                    end = right;
                }
                left--;
                right++;
            }
        }
        return s.substring(start, end+1);
    }
}
