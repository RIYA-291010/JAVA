//PRINT THE REVERSE OF A NUMBER BY GETTING THE NUMBER INPUT FROM THE USER (USING WHILE LOOP).
import java.util.*;
public class loops_7{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER THE NUMBER N : ");
        int n=sc.nextInt();
        while(n>0){
            int ld= n%10;
            
            System.out.print(ld);
            n/=10;
        }
    }
}
