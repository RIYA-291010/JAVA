//PRINT ALL THE PRIMES IN A GIVEN RANGE
import java.util.*;
public class functions_9 {
    public static boolean isprime(int n){    //function for checking the numbers whether they are prime or not
        for(int i=2;i<=n-1;i++){
            if(n%i==0){
                return false;
            }
        }return true;
    }

    public static void primeinrange(int start,int end){    //function for getting primes in range
        System.out.println("ALL THE PRIMES IN THE GIVEN RANGE FROM "+start+ " TO "+end+" ARE:");

        for(int i=start;i<=end;i++){

            if(isprime(i)){
                
                System.out.print(i+" ");
            }

        }System.out.println();
        
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER THE VALUE OF THE START:");
        int start=sc.nextInt();
        System.out.println("ENTER THE VALUE OF THE END RANGE:");
        int end=sc.nextInt();

        //validate the range
        if(start>end){
            System.out.println("INVALID RANGE!");
        }else{
            
            primeinrange(start,end);
        }
    }
    
}
