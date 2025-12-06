

import java.util.*;
public class four
{
    public static void main(String [] args){
        
        int[] nums = {5, 2, 9, 1, 10};
        int small = nums[0], large = nums[0];
        for (int x : nums) {
            if (x < small) small = x;
            if (x > large) large = x;
        }
        System.out.println("Smallest: " + small);
        System.out.println("Largest: " + large);
    }
}