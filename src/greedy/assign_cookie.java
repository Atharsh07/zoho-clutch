package greedy;

import java.util.ArrayList;
import java.util.Arrays;

public class assign_cookie {

    public static void main(String[] args) {
        int[] greed = {1 , 5, 3, 3, 4};
        int[] parent = {4, 2, 1, 2, 1, 3};
    }

    public static int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);

        int i = 0, j = 0;
        while(i < s.length){
            if(g[j] >= s[i]){
                j++;
            }
            i++;
        }

        return j;

    }

}

class lemonadeChange{
    public static void main(String[] args) {
        int[] arr = {5,5,5,10,20};
        System.out.println(f(arr));
    }
    public  static boolean f(int[] bills){
        int five = 0, ten  =0;
        for (int j : bills) {
            if (j == 5) {
                five++;
            } else if (j == 10) {
                if (five > 0) {
                    five--;
                    ten++;
                } else {
                    return false;
                }
            } else {
                if (five > 0 && ten > 0) {
                    five--;
                    ten--;
                } else if (five >= 3) {
                    five -= 3;
                } else {
                    return false;
                }
            }
        }
        return true;
    }
}

class shortestJobFirst{
    public static void main(String[] args) {
        int[] arr = {4, 3, 7, 1, 2};
        System.out.println(f(arr));
    }
    public static int f(int[] arr){
        Arrays.sort(arr);
        int time = 0, wt = 0;
        for(int i : arr){
            wt += time;
            time += i;
        }
        return wt/arr.length;
    }
}

class jumpGame{
    public static void main(String[] args) {
        int[] jump = {2,3,1,1,4};
        System.out.println(f(jump));
    }
    public static boolean f(int[] arr){
        int maxLen = 0;
        for(int i = 0; i<arr.length-1; i++){
            if(i > maxLen) return false;
            maxLen = Math.max(maxLen, i + arr[i]);
        }
        return true;
    }
}

class jumpGameMin{
    public static void main(String[] args) {
        int[] nums = {2,3,1,1,4};
        System.out.println(f(nums));
    }
    public static int f(int[] nums){
        int left = 0, right = 0;
        int jumps = 0;
        while(right < nums.length - 1){
            int far = Integer.MIN_VALUE;
            for(int i = left; i<=right; i++){
                far = Math.max(far, i + nums[i]);
            }
            jumps++;
            left = right + 1;
            right = far;
        }
        return jumps;
    }
}

class jobSequenceing{
    public static void main(String[] args) {
        int[] deadline = {4, 1, 1, 1};
        int[] profit = {20, 10, 40, 30};
        System.out.println(f(deadline, profit));
    }
    public static  ArrayList<Integer> f(int[] deadline, int[] profit){
        int n = deadline.length;
        int[][] jobs = new int[n][2];

        for(int i = 0; i<n; i++){
            jobs[i][0] = profit[i];
            jobs[i][1] = deadline[i];
        }

        Arrays.sort(jobs, (a,b) -> b[0] - a[0]);

        int maxDeadline = Arrays.stream(deadline).max().getAsInt();
        boolean[] slots = new boolean[maxDeadline + 1];

        int count = 0;
        int total = 0;

        for(int i = 0; i<n; i++){
            int pr = jobs[i][0];
            int dl = jobs[i][1];

            for (int j = dl; j >= 1; j--) {
                if (!slots[j]) {
                    slots[j] = true;
                    count++;
                    total += pr;
                    break;
                }
            }

        }

        return new ArrayList<>(Arrays.asList(count, total));
    }
}

class N_Meeting_one_room{
    public static void main(String[] args) {
        int[] start = {10, 12, 20};
        int[] end = {20, 25, 30};
        System.out.println(f(start, end));
    }
    public static  int f(int[] start, int[] end){
        int[][] meetings = new int[start.length][2];
        for(int i = 0; i<start.length; i++){
            meetings[i][0] = start[i];
            meetings[i][1] = end[i];
        }
        Arrays.sort(meetings, (a,b) -> a[1] - b[1]);

        int lastTime = -1;
        int count = 0;
        for(int i = 0; i<start.length; i++){
            if(meetings[i][0] > lastTime){
                count++;
                lastTime = meetings[i][1];
            }
        }
        return count;
    }
}

class Non_overlaping {
    public static void main(String[] args) {
        int[][] intervals = {
                {1, 2},
                {2, 3},
                {3, 4},
                {1, 3}
        };
        System.out.println(f(intervals));
    }

    public static int f(int[][] intervals) {
        int count = 0;
        Arrays.sort(intervals, (a, b) -> a[1] - b[1]);
        int lastTime = -1;
        for (int i = 0; i < intervals.length; i++) {
            if (intervals[i][0] > lastTime) {
                count++;
                lastTime = intervals[i][1];
            }
        }
        return count;
    }
}

