//WRITE A PROGRAM TO GET THE FACTORIAL OF A NUMBER
import java.util.*;
public class functions_5 {
    public static long calculatefactorial(long n){
        long fact=1;
        for(int i=1;i<=n;i++){
            fact=fact*i;
        }
        return fact;
    }

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER THE NUMBER n:");
        long n=sc.nextLong();
        long ans= calculatefactorial(n);
        System.out.println("THE FACTORIAL IS : "+ans);
    }
    
}
