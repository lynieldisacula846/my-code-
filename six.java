
import java.util.*;
public class six
{
    public static void main(String [] args){
        
        int[] arr = {1, 2, 3, 4, 5, 7};
        int sum = 0, count = 0;

        for (int x : arr) {
            if (x % 2 != 0) { 
                sum += x;
                count++;
            }
        }

        if (count > 0) {
            double average = (double) sum / count;
            System.out.println("Average of odd numbers: " + average);
        } else {
            System.out.println("No odd numbers found.");
        }
    }
}
    
