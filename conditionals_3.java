// IF ELSE STATEMENT
// CODE TO DETERMINE WHETHER A NUMBER IS ODD OR EVEN
import java.util.*;
public class conditionals_3 {
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the number n : ");
        int n = sc.nextInt();
        if (n%2==0){
            System.out.println("THE NUMBER IS EVEN");

        }
        else{
            System.out.println("THE NUMBER IS ODD");

        }
    }
    
}
