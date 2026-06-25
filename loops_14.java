//CONTINUE STATEMENT
// DISPLAY ALL THE NUMBERS ENTERED BY THE USER EXCEPT MULTIPLES OF 10
import java.util.*;
public class loops_14 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        

        do{
            System.out.println("ENTER YOUR NUMBER: ");
            int n = sc.nextInt();
            

            if(n%10==0){
                continue;
            }
            System.out.println("THE NUMBER IS : "+n);
        } while(true);
        
    }
    
}
