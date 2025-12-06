

import java.util.*;
public class two
{
    public static void main(String [] args){
        int[] arr = {7, 1, 7, 4, 7, 2, 3, 7, 9, 7};
        int count7 = 0;
        for (int x : arr) {
            if (x == 7) count7++;
        }
        System.out.println("Number of 7 is: " + count7);
    }
}