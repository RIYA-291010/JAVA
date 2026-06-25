//BREAK STATEMENT
// PRINT NUMBERS FROM 1 TO N BUT AS VALUE EQUALS 5 STOP THE LOOP
import java.util.*;
public class loops_10 { 
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER THE VALUE OF N : ");
        int n= sc.nextInt();
        for(int i=1; i<=n; i++){
            
            if(i==5){
                break;
            }

            System.out.println(i);

        }System.out.println("I AM OUT OF THIS LOOP AS THE VALUE GETS EQUAL TO 5");

    }
    
}
