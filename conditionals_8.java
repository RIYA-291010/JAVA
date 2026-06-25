// SWITCH STATEMENT
// MOOD TO EAT WHAT?
import java.util.*;
public class conditionals_8 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER ANY NUMBER B/W 1 AND 3 DEPENDING ON YOUR MOOD: ");
        int n= sc.nextInt();
        switch(n){
            case 1:  System.out.println("I WANT OT EAT SAMOSA");
            break;
            case 2: System.out.println("I WANT TO EAT BURGER ");
            break;
            case 3: System.out.println("I WANT OT EAT CHIPS");
            break;
            default: System.out.println("I WANT TO EAT HEALTHY HOME COOKED MEAL");}
           
        }
    }
    

