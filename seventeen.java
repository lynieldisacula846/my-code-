
import java.util.*;
public class seventeen
{
    public static void main(String [] args){
        
        int[] arr = {5, 8, 3, 10, 7}; 

        if (arr.length < 2) {
            System.out.println("Array must have at least 2 numbers.");
            return;
        }

        int highest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int x : arr) {
            if (x > highest) {
                second = highest;
                highest = x;
            } else if (x > second && x != highest) {
                second = x;
            }
        }

        if (second == Integer.MIN_VALUE) {
            System.out.println("No second highest number exists.");
        } else {
            System.out.println("Second highest: " + second);
        }
    }
}
    
