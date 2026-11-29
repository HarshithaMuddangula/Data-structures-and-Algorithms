import java.util.Scanner;
import java.util.Arrays;
import java.util.ArrayList;

public class Assignments {
    static void main() {
//        int[][] accounts = {
//                {1,2,3,4},
//                {9},
//                {5,6}
//        };
        int[] nums = {1,2,3,4,0};
        int[] index = {0,1,2,3,0};
//        System.out.println(Arrays.toString(buildArray(nums)));
//        System.out.println(Arrays.toString(concatenation(nums)));
//        System.out.println(Arrays.toString(runningSum(nums)));
//        System.out.println(richCustoWealth(accounts));
//        System.out.println(Arrays.toString(shuffleArray(nums,3)));
//        System.out.println(candy(nums,3));
//        System.out.println(goodPairs(nums));
//        System.out.println(Arrays.toString(smallerNumbers(nums)));
        System.out.println(Arrays.toString(targetArray(nums,index)));
    }
    //1389. Create Target Array in the Given Order
    static int[] targetArray(int[] nums,int[] index) {
        ArrayList<Integer> list = new ArrayList<>();
        int[] target = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            list.add(index[i],nums[i]);
        }
        for (int i = 0; i < nums.length; i++) {
            target[i] = list.get(i);
        }
        return target;
    }

    //1365. How Many Numbers Are Smaller Than the Current Number
    static int[] smallerNumbers(int[] nums){
        int[] arr = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            int count = 0;
            for (int j = 0; j < nums.length; j++) {
                if( nums[j] < nums[i]){
                    count++;
                }
            }
          arr[i] = count;
        }
        return arr;
    }
    //1512. Number of Good Pairs
    static int goodPairs(int[] nums){
        int goodpairs = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i+1 ; j < nums.length; j++) {
                if(nums[i] == nums[j]) goodpairs++;
            }
        }
        return goodpairs;
    }
    //Kids With the Greatest Number of Candies
    static ArrayList<Boolean> candy(int[] candies,int extracandies){
        ArrayList<Boolean> list = new ArrayList<>();
        int max = 0;
        for (int i = 0; i < candies.length; i++) {
            if (candies[i] > max) max = candies[i];
        }
        for (int i = 0; i < candies.length; i++) {
            list.add(candies[i] + extracandies >= max);
        }
        return list;
    }
    //Shuffle the Array
    static int[] shuffleArray(int[] nums,int n){
        int[] ans = new int[n*2];
        for (int i = 0; i < n; i+=1) {
            ans[2*i] = nums[i] ;
            ans[2*i+1] = nums[i+n];
        }
        return ans;
    }
    //Richest Customer Wealth
    static int richCustoWealth(int[][] accounts){
        int maxWealth = 0;
        for (int i = 0; i < accounts.length; i++) {
            int sum = 0;
            for (int j = 0; j < accounts[i].length; j++) {
                sum += accounts[i][j];
            }
            if(sum > maxWealth) maxWealth = sum;
        }
        return maxWealth;
    }

    //Running Sum of 1d Array
    static int[] runningSum(int[] nums){
        int[] ans = new int[nums.length];
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            ans[i] = sum;
        }
        return ans;
    }

    //Concatenation of Array
    static int[] concatenation(int[] nums){
        int n = nums.length;
        int[] ans = new int[n * 2];
        for (int i = 0; i < n; i++) {
             ans[i] = nums[i];
            ans[i+n] = nums[i];
        }
        return ans;
    }
    //Build Array from Permutation
    static int[] buildArray(int[] nums){
        int[] ans = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            ans[i] = nums[nums[i]];
        }
        return ans;
    }
}
