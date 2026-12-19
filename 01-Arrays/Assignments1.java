import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Assignments1 {
    static void main() {
        Scanner in = new Scanner(System.in);
//        String sentence = in.next();
//        System.out.println(pangram(sentence));

//        ArrayList<ArrayList<String>> items = new ArrayList<>();
//        int n = in.nextInt();
//        int m = in.nextInt();
//        for (int i = 0; i < n; i++) {
//            items.add(new ArrayList<>());
//        }
//        for (int i = 0; i < n; i++) {
//            for (int j = 0; j < m; j++) {
//                items.get(i).add(in.next());
//            }
//        }
//        String ruleKey = in.next();
//        String ruleValue = in.next();
//        System.out.println(matchingRule(items,ruleKey,ruleValue));
//        int n = in.nextInt();
//        int[] nums = new int[n];
//        for (int i = 0; i < n; i++) {
//            nums[i] = in.nextInt();
//        }
//        System.out.println(bikerAltitude(nums));

//        int[][] arr ={{1,1,0},
//                {1,0,1},
//                {0,0,0}
//        };
//        System.out.println(Arrays.deepToString(imageFlip(arr)));

        int m = 2;
        int n = 3;
        int[][] indices = {{0,1},{1,1}};
        System.out.println(matrix(m,n,indices));

    }
    //1252. Cells with Odd Values in a Matrix
    static int matrix(int m, int n,int[][] indices){
        int[][] matrix = new int[m][n];
        for (int k = 0; k < indices.length; k++) {
            int r = indices[k][0];
            int c = indices[k][1];

            for (int j = 0; j < n; j++) {
                matrix[r][j]++;
            }
            for (int i = 0; i < m; i++) {
                matrix[i][c]++;
            }
        }
        int count = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if(matrix[i][j] % 2 != 0) count++;
            }
        }
        return count;
}
    //832. Flipping an Image
    static int[][] imageFlip(int[][] arr){
        for (int i = 0; i < arr.length; i++) {
            int start = 0;
            int end = arr[i].length - 1;
            while (start < end) {
                    int temp = arr[i][start];
                    arr[i][start] = arr[i][end];
                    arr[i][end] = temp;
                    start++;
                    end--;
                }
            for (int j = 0; j < arr[i].length; j++) {
                if(arr[i][j] == 0)  arr[i][j] = 1;
                else arr[i][j] = 0;
            }
        }
        return arr;
    }
    //1732. Find the Highest Altitude
    static int bikerAltitude(int[] gain){
        int currentAltitude = 0;
        int maxAltitude = 0;
        for (int i = 0; i < gain.length; i++) {
            currentAltitude += gain[i];
            if(currentAltitude > maxAltitude) maxAltitude = currentAltitude;
        }
        return maxAltitude;
    }
    //1773. Count Items Matching a Rule
    static int matchingRule(ArrayList<ArrayList<String>> items,String ruleKey,String ruleValue){
        int index;
        if(ruleKey.equals("type")) index = 0;
        else if (ruleKey.equals("color")) index = 1;
        else index = 2;
        int count = 0;
        for (int i = 0; i < items.size(); i++) {
            if(items.get(i).get(index).equals(ruleValue)) count++;
        }
        return count;
    }
    //1832. Check if the Sentence Is Pangram
    static boolean pangram(String sentence){
        if(sentence.length() < 26) return false;
        boolean[] seen = new boolean[26];
        for (int i = 0; i < sentence.length(); i++) {
            char ch = sentence.charAt(i);
            int index = ch - 'a';
            seen[index] = true;
        }
        for (int i = 0; i < seen.length; i++) {
            if(!seen[i]) return false;
        }
        return true;
    }
    }


