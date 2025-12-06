
import java.util.*;
public class twelve
{
    public static void main(String [] args){
        
        int[] arr = {5, 1, 5, 3, 5, 7};
        int find = 5, count = 0;

        for (int x : arr) {
            if (x == find) count++;
        }

        if (count >= 3)
            System.out.println(find + " appears at least 3 times.");
        else
            System.out.println("Less than 3 times.");
    }
}

    
