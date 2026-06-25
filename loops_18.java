//WRITE A JAVA PROGRAM THAT READS A SET OF INTEGERS, AND THEN PRINTS THE SUM OF EVEN AND ODD INTEGERS
import java.util.*;
public class loops_18 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int sumeven=0;
        int sumodd=0;
        System.out.println("Enter the number of integers n:");
        int n=sc.nextInt();

        System.out.println("Enter " +n+ " integers: ");

        for(int i=1; i<=n; i++){
            int num=sc.nextInt();
            if(num%2==0){
                sumeven=sumeven+num;
            }else{
                sumodd=sumodd+num;
            }n=n-1;    // TO FORWARD THE LOOP
        }System.out.println("THE SUM OF EVEN IS : "+sumeven);
        System.out.println("THE SUM OF ODD IS : "+sumodd);
    }
    
}
