import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Assignments1 {
    static void main() {
        Scanner in = new Scanner(System.in);
        int[] nums = {1,2,3,1,2,3};
        System.out.println(Arrays.toString(shuffleArray(nums,3)));
    }
    static int[] targetArray(int[] nums,int[] index){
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
    static int[] smallerNumbers(int[] nums){
        int[] arr = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            int count = 0;
            for (int j = 0; j < nums.length; j++) {
                if(nums[i] < nums[j] && i != j) count++;
            }
            arr[i] = count;
        }
        return arr;
    }
    static int goodPairs(int[] nums){
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i+1; j < nums.length; j++) {
                if(nums[i] == nums[j]) count++;
            }
        }
        return count;
    }
    static ArrayList<Boolean> candy(int[] nums,int extra){
        ArrayList<Boolean> arr = new ArrayList<>();
        int max= 0;
        for (int i:nums) {
            if(nums[i] > max) max = nums[i];
        }
        for (int i : nums) {
            arr.add(nums[i] + extra >= max);
        }
        return arr;
    }
    static int[] shuffleArray(int[] nums,int n){
        int[] arr = new int[n*2];
        for (int i = 0; i < n; i++) {
            arr[2 * i] = nums[i];
            arr[2 * i + 1] = nums[i + n];
        }
        return arr;
    }
}
