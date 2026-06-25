// WHILE LOOP
// PRINT THE SUM OF FIRST N NATURAL NUMBERS USING WHILE LOOP BY TAKING THE INPUT FROM THE USER FOR N 
import java.util.*;
public class loops_4 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int counter=1;
        int sum=0;
        System.out.println("ENTER THE VALUE FOR N :");
        int n = sc.nextInt();
        while(counter<=n){
            sum=sum+counter;
            counter++;
           
        }
         System.out.println("THE SUM IS: " + sum);

    }
    
}
