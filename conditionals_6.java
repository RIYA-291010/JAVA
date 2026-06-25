// ELSE IF STATEMENT
// PRINT THE LARGEST OF 3 NUMBERS
import java.util.*;
public class conditionals_6 {
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.println("ENTE RTHE FIRST NUMBER A : ");
        int a = sc.nextInt();
        System.out.println("ENTER TEH SECOND NUMBER B : ");
        int b = sc.nextInt();
        System.out.println("ENTER THE THIRD NUMBER C : ");
        int c = sc.nextInt();

        if (a>=b && a>=c){
            System.out.println("THE LARGEST OF 3 NUMBERS IS A : "+a);
        }else if (b>=c){
            System.out.println("THE LARGEST OF 3 NUMBERS IS B : "+b);
        }else{
            System.out.println("THE LARGEST OF 3 NUMBERS IS C : "+c);
        }
    }
    
}
