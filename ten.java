
import java.util.*;
public class ten
{
    public static void main(String [] args){
        
        int[] arr = {5, 7, 9, 2, 11};

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
               System.out.println("First even at index: " + i);
               break;
            }
        }
    }
}