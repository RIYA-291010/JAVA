//CHECK PRIME IN OPTIMIZED WAY(return true if prime and false if not)
import java.util.*;
public class functions_8 {

    public static boolean isprime(int n){
        //corner case for 2
        if(n==2){
            return true;
        }

        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
            return false;
            }
        }return true;
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER THE VALUE OF n:");
        int n=sc.nextInt();
        System.out.println(isprime(n));
    }
    
}
