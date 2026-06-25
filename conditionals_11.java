//WRITE A JAVA CODE WHICH PRINTS THAT YOU HAVE FEVER IF YOUR BODY TEMPERATURE IS ABOVE 100 OTHERWISE NOT
import java.util.*;
public class conditionals_11 {
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.println("ENTER YOUR BODY TEMPERATURE IN DEGREE CELSIUS: ");
        float temp=sc.nextFloat();
        if(temp>100){
            System.out.println("YOU HAVE FEVER! KINDLY CONSULT DOCTOR.");
        }else{
            System.out.println("YOU ARE OK:) YOU DON'T HAVE ANY FEVER.");
        }
    }
    
}
