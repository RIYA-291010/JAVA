//IF ELSE STATEMENT
// CODE TO PRINT THE LARGEST OF TWO NUMBERS
import java.util.*;
public class conditionals_2 {
    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number a: ");
        int a = sc.nextInt();
        System.out.println("Enter the second number b:");
        int b = sc.nextInt();

        if ( a>=b){
            System.out.println("The maximum of two numbers is : " +a);
        }
        else{
            System.out.println("The maximum of two numbers is : "+b);
        }

    }
    
    
}
