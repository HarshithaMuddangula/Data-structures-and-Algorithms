import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Assignments1 {
    static void main() {
        Scanner in = new Scanner(System.in);
//        String sentence = "abcdefghijklmnopqrstuvwxyz";
//        System.out.println(pangram(sentence));            //true
//        String[][] grid = {
//                {"phone", "blue", "pixel"},
//                {"computer", "silver", "lenovo"},
//                {"phone", "gold", "iphone"}
//        };
//        ArrayList<ArrayList<String>> items = new ArrayList<>();
//        for (int i = 0; i < grid.length; i++) {
//            ArrayList<String> row = new ArrayList<>();
//            for (int j = 0; j < grid[i].length; j++) {
//                row.add(grid[i][j]);
//            }
//            items.add(row);
//        }
//        System.out.println(items);
//        System.out.println(matchingRule(items,"color","silver"));     //1
//        int[] gain = {-5,1,5,0,-7};
//        System.out.println(bikerAltitude(gain));          //1


    }
    //832. Flipping an Image
//    static int[][] imageFlip(int[][] arr){
//
//    }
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


