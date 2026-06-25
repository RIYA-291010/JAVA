//WRITE A JAVA PROGRAM BY GETTING INPUT FROM THE USER AND DETERMINE WHETHER IT IS POSITIVE OR NEGATIVE
import java.util.*;
public class conditionals_10 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER THE NUMBER : ");
        int n = sc.nextInt();
        if (n>=0){
            System.out.println("The number is POSITIVE");
        }else{
            System.out.println("THE NUMBER IS NEGATIVE");
        }

    }
    
}
