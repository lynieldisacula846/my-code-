
import java.util.*;
public class seven
{
    public static void main(String [] args){
        
        int[] arr = {1, -2, 3, -4, 5};

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0)
                arr[i] = -arr[i];
        }

        
        for (int x : arr) {
            System.out.print(x + " ");
        }
    }
}
    
