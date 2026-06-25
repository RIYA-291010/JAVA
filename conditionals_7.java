// TERNARY OPERATOR
//CODE TO DETERMINE WHETHER A STUDENT IS PASS OR FAIL USING TERNARY OPERATOR
import java.util.*;
public class conditionals_7 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER THE MARKS: ");
        int marks= sc.nextInt();
        String status= (marks>=33) ? ("PASS"): ("FAIL");
        System.out.println("THE STATUS OF THE STUDENT IS : "+status); 
    }
    
}
