// BREAK STATEMENT
// WRITE A JAVA CODE WHICH KEEP ENTERING NUMBERS TILL USER ENTERS A MULTIPLE OF 10
import java.util.*;
public class loops_11 {
    public static void main(String args[] ){
        Scanner sc = new Scanner(System.in);
        do{
            System.out.println("Enter your number n : ");
            int n = sc.nextInt();

            if(n%10==0){
                break;
            }

            System.out.println(n);
        }while(true);
        
        System.out.println("I CAN'T PRINT THIS NUMBER AS IT IS A MULTIPLE OF 10");
    }
    
}
