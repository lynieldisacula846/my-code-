
import java.util.*;
public class fifteen
{
    public static void main(String [] args){
         Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];

        for (int i = 0; i < 5; i++) {
           System.out.print("Enter number: ");
           arr[i] = sc.nextInt();
        }

        System.out.println("Numbers > 50:");
        for (int x : arr) {
           if (x > 50) System.out.println(x);
        }

    }
}