package zoho.medium;
import java.util.*;
//Longest Palindromic Substring   (no consecutive)
class lps{
    public static void main(String[] args) {

    }

    public static String lps(String s){
        if (s == null || s.isEmpty()) return "";

        int start = 0, end = 0;

        for (int i = 0; i < s.length(); i++) {
            // Odd length
            int left = i, right = i;
            while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
                if (right - left + 1 > end - start + 1) {
                    start = left;
                    end = right;
                }
                left--;
                right++;
            }

            // Even length
            left = i;
            right = i + 1;
            while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
                if (right - left + 1 > end - start + 1) {
                    start = left;
                    end = right;
                }
                left--;
                right++;
            }
        }

        return s.substring(start, end + 1);
    }

}
//Longest Substring Without Repeating Characters
class  longestSubstring{
    public static void main(String[] args) {

    }

    public static int solve(String s){
        if (s == null) return 0;

        HashSet<Character> set = new HashSet<>();
        int left = 0, right = 0;
        int maxLen = 0;

        while (right < s.length()) {
            char ch = s.charAt(right);

            if (!set.contains(ch)) {
                set.add(ch);
                maxLen = Math.max(maxLen, right - left + 1);
                right++;
            } else {
                // Remove character from the left side of window
                set.remove(s.charAt(left));
                left++;
            }
        }

        return maxLen;
    }

}
//count and say
class count_say{
    public static void main(String[] args) {

    }
    public static String countAndSay(int n){
        if(n==1){
            return "1";
        }
        String s= countAndSay(n-1); //recurcive call;
        StringBuilder sb = new StringBuilder("");
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            int count=1;
            while(i<s.length()-1 && ch==s.charAt(i+1)){
                count++;
                i++;
            }
            sb.append(count).append(ch);

        }
        return sb.toString();
    }
}
//container with most water
class container_water{
    public static int maxArea(int[] height){
        int start = 0;
        int end = height.length -1;
        int area = 0;
        while(start < end ){
            int wh = end-start;
            int ht = Math.min(height[start], height[end]);
            area = Math.max(wh*ht,area);
            if(height[start]<height[end]){
                start++;
            }else{
                end--;
            }
        }
        return area;
    }
}
//rotate array k
class rotate_array{
    void rotate_array_k(int[] nums, int k){
        int n = nums.length;
        k = k%n;
        int[] temp = new int[k];
        for(int i =0; i<k; i++){
            temp[i]=nums[n-k+i];
        }
        for(int i = n-k-1; i>=0; i--){
            nums[i+k] = nums[i];
        }
        for(int i =0; i<=k-1; i++){
            nums[i]=temp[i];
        }

    }
}
//Zigzag Conversion
class Zigzag_Conversion{
    String convert(String s, int numRows){
        String[] ans = new String[numRows];
        for(int i = 0; i<numRows; i++){
            ans[i] = "";
        }
        int i = 0;
        while (i < s.length()){
            for(int index = 0; index<numRows && i<s.length(); index++){
                ans[index] += s.charAt(i++);
            }
            for(int index = numRows-2; index>0; index--){
                ans[index] += s.charAt(i++);
            }
        }
        String res = "";
        for(String str : ans){
            res += str;
        }
        return res;
    }
}
//k-diff pairs
class k_diff_pairs{
    int k_diff_Pairs(int[] arr, int k){
        if(k<0) return 0;
        int res  = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i<arr.length; i++){
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }
        for(int n : map.keySet()){
            if(k == 0){
                if(map.get(n)>=2) res++;
            }else{
                if(map.containsKey(n+k)) res++;
            }
        }
        return res;
    }
}
//Decode String
class Decode_String{
    public String decodeString(String s) {
        Stack<Integer> numStack = new Stack<>();
        Stack<StringBuilder> strStack = new Stack<>();

        int num = 0;
        StringBuilder ans = new StringBuilder();

        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                num = (num * 10) + (ch - '0');
            } else if (ch == '[') {
                numStack.push(num);
                num = 0;
                strStack.push(ans);
                ans = new StringBuilder();
            }else if (ch == ']'){
                String str = ans.toString();
                ans = new StringBuilder(str.repeat(numStack.pop()));
                ans = strStack.pop().append(ans);
            }else{
                ans.append(ch);
            }
        }
        return ans.toString();
    }
}
//Remove All Occurrences of a Substring
class Remove_Occurrences{
    public String removeOccurrences(String s, String part) {
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i<s.length(); i++){
            sb.append(s.charAt(i));
            if(sb.length() >= part.length()){
                if(sb.substring(sb.length() - part.length()).equals(part)){
                    sb.setLength(sb.length() - part.length());
                }
            }
        }

        return sb.toString();
    }
}
//Total Decoding Messages
class DecodingMeassage{
    public static void main(String[] args) {
        String digit = "123";

    }
    public static int countWays(String digits) {
        if (digits == null || digits.length() == 0) return 0;
        Map<Integer, Integer> memo = new HashMap<>();
        return helper(digits, 0, memo);
    }
    public static int helper(String s, int index, Map<Integer, Integer> memo){
        if(s.length() == index) return 1;
        if(s.charAt(index) == '0') return 0;

        if(memo.containsKey(index)) return memo.get(index);

        int ways = helper(s, index + 1, memo);

        if(index + 1 < s.length()){
            int num = Integer.parseInt(s.substring(index, index+2));
            if(num <= 26){
                ways += helper(s, index+2, memo);
            }
        }
        memo.put(index, ways);
        return ways;
    }
}

