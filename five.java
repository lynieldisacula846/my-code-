

import java.util.*;
public class five
{
    public static void main(String [] args){
        
        int[] arr = {3,9,5,7,2};
        int find = 7;
        
        for (int x : arr){
            if (x == find){
                System.out.println("Found " + find);
                break;
            }
        }
    }
}