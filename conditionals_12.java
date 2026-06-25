//Write a Java program to input week number(1-7) and print day of week name using switch case
import java.util.*;
public class conditionals_12 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER THE WEEK NUMBER B/W 1 AND 7: ");
        int n = sc.nextInt();
        switch(n){
            case 1: System.out.println("SUNDAY");
            break;
            case 2: System.out.println("MONDAY");
            break;
            case 3: System.out.println("TUESDAY");
            break;
            case 4: System.out.println("WEDNESDAY");
            break;
            case 5: System.out.println("THURSDAY");
            break;
            case 6: System.out.println("FRIDAY");
            break;
            case 7: System.out.println("SATURDAY");
            break;
            default: System.out.println("HII ! IT'S ANOTHER WEEK ");
            }
    }
    
}
