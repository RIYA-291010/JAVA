//WRITE A JAVA CODE TO PRINT THE FACTORIAL OF ANY NUMBER N PROVIDED BY THE USER
import java.util.*;
public class loops_17 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER THE NUMBER N : ");
        long n = sc.nextLong();  // LONG IS USED BECAUSE THE FACTORIAL OF GREATER NUMBERS HAVE A LARGE RANGE 
        long fact=1;
        for(int i=1;i<=n;i++){
            fact=fact*i;
        }
        System.out.println("THE FACTORIAL IS : "+fact);
    }
    
}
