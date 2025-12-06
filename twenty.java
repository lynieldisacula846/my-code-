
import java.util.*;
public class twenty
{
    public static void main(String [] args){
        
        int[] arr = {12, 25, 30, 18, 40, 22, 7, 50};

        System.out.println("Even numbers greater than 20:");
        for (int x : arr) {
            if (x % 2 == 0 && x > 20) {
                System.out.println(x);
            }
        }
    }
}
    