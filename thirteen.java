
import java.util.*;
public class thirteen
{
    public static void main(String [] args){
        
        int[] grades = {80, 74, 90, 60, 75};
        int pass = 0, fail = 0;

        for (int g : grades) {
            if (g >= 75) {
                pass++;
            } else {
                fail++;
            }
        }

        System.out.println("Passed: " + pass);
        System.out.println("Failed: " + fail);
    }
}
    
