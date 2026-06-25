// SWITCH STATEMENT
// CALCULATOR
import java.util.*;
public class conditionals_9 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER THE FIRST NUMBER A: ");
        int a = sc.nextInt();
        System.out.println("ENTER THE SECOND NUMBER B: ");
        int b = sc.nextInt();
        System.out.println("ENTER THE OPERATOR: ");
         char op= sc.next().charAt(0);

         switch(op){
            case '+': System.out.println("ADD: "+(a+b));
            break;
            case '-': System.out.println("SUBTRACT : "+(a-b));
            break;
            case '*': System.out.println("PRODUCT : "+(a*b));
            break;
            case '/': System.out.println("DIVIDE: "+(a/b));
            break;
            case '%': System.out.println("REMAINDER: "+(a%b));
            break;
            default: System.out.println("INCORRECT OPERATOR");
         }
    }
    
}
