/* Write a java program 
in which
input the side of the square
and you have to calculate
the area of the square*/
import java.util.*;
public class variables_9 {
    
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the side of the Square s: ");
        float s = sc.nextFloat();
        float area= s*s;
        System.out.println("THE AREA OF THE SQUARE FOR THE GIVEN SIDE IS : ");
        System.out.println(area);

    }
}
