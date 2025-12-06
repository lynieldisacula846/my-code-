

import java.util.*;
public class one
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        int number;
        do {
            System.out.print("Enter a number between 1 and 100: ");
            number = sc.nextInt();
        } while (number < 1 || number > 100);
        System.out.println("You entered: " + number);
   }
}   