// STORE AND PRINT THE REVERSE OF A NUMBER USING WHILE LOOP
import java.util.*;
public class loops_8 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER THE NUMBER N : ");
        int n = sc.nextInt();
        int reverse=0;

        while(n>0){
            int ld = n%10;
            reverse= (reverse*10)+ld;
            n/=10;
        }
        System.out.print("THE REVERSE OF THE NUMBER IS : "+reverse);
    }
    
}
