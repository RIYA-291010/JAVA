//CHECK IF A NUMBER IS PRIME OR NOT  (print true for prime and false for not prime)
import java.util.*;
public class functions_7{

    public static boolean isprime(int n){
        
    //corner case
    //2
    if(n==2){
        return true;
    }

        
        for(int i=2;i<=n-1;i++){
            if(n%i==0){
               return false;
            }
        }return true;
    }

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER THE NUMBER n:");
        int n=sc.nextInt();
        System.out.println(isprime(n));
    }
    
}
