
import java.util.*;
public class sixteen
{
    public static void main(String [] args){
        
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();
        int digits = 0;

        if (num == 0) {
            digits = 1; 
        } else {
            while (num != 0) {
                num /= 10;
                digits++;
            }
        }

        System.out.println("Digits: " + digits);
    }
}
    
