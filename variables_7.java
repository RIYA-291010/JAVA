/* WRITE A CODE TO CALCULATE
 THE AREA AND THE CIRCUMFERENCE OF THE CIRCLE 
 FOR A GIVEN RADIUS BY THE USER. */
 import java.util.*;
  public class variables_7 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Radius r :");
        float r= sc.nextFloat();
        float area= (3.14f)*r*r;
        float circum= (2*3.14f)*r;
        System.out.println("The Area of the circle for the given radius is :");
        System.out.println(area);
        System.out.println("The circumference of the circle for the given radius is : ");
        System.out.println(circum);

    }
    
}
