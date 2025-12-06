
import java.util.*;
public class nine
{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        
        int sum = 0, n;
        do {
            System.out.print("Enter number (0 to stop): ");
            n = sc.nextInt();
            sum += n;
        } while (n != 0);
        System.out.println("Sum: " + sum);
    }
}