//BREAK STATEMENT
// KEEP ENTERING NUMBERS FROM 1 TO N BY GETTING THE INPUT FOR N FROM THE USER, TILL THE NUMBER IS A MULTIPLE OF 10
import java.util.*;
public class loops_12 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.println("ENTER THE VALUE FOR N: ");
        int n= sc.nextInt();

        for(int i=1; i<=n;i++){

            if(i%10==0){
                break;
            }
            System.out.println(i);

        }
        System.out.println("I AM OUT OF THE LOOP ");
    }
    
}
