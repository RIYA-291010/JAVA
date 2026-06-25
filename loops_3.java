// WHILE LOOP
// PRINT NUMBERS FROM 1 TO N BY TAKING THE INPUT OF N FROM THE USER USING WHILE LOOP
import java.util.*;
public class loops_3 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int counter=1;
        System.out.println("ENTER THE VALUE OF N: ");
        int n = sc.nextInt();

        while(counter<=n){
            System.out.println(counter);
            counter++;
        }
    }
    
}
