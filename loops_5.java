//FOR LOOP
// PRINT HELLO WORLD N TIMES BY TAKING THE INPUT FOR N BY THE USER
import java.util.*;
 public class loops_5 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER THE VALUE FOR N : ");
        int n= sc.nextInt();
        for(int i=1; i<=n; i++){
            System.out.println("HELLO WORLD!");
        }
        
    }
    
}
