// WRITE A JAVA CODE TO CHECK WHETHER A NUMBER IS PRIME OR COMPOSITE
import java.util.*;
public class loops_15 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your number n: ");
        int n = sc.nextInt();

        if(n==2){
            System.out.println("IT IS A PRIME NUMBER.");
        }else{
            boolean prime=true;
            for(int i=2;i<=(n-1);i++){
                if(n%i==0){
                    prime=false;
                }
            }
            if(prime==true){
                System.out.println("IT IS A PRIME NUMBER.");
            }else{
                System.out.println("IT IS NOT A PRIME NUMBER. IT IS A COMPOSITE NUMBER!");
            }
        }
    }
    
}
