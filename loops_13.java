// CONTINUE STATEMENT
// PRINT ALL THE NUMBERS FROM 1 TO N EXCEPT 3 BY GETTING THE INPUT FOR N FROM THE USER
import java.util.*;
public class loops_13 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER THE VALUE FOR N : ");
        int n = sc.nextInt();

        for(int i=1;i<=n;i++){

            if(i==3){
                continue;
            }

            System.out.println(i);
        }
        System.out.println("ALL THE NUMBERS ARE PRINTED EXCEPT FOR 3.");
    }
    
}
