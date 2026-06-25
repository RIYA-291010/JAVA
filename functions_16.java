//PRACTICE QUESTION 5
// DIFFERENT METHODS OF MATH CLASS IN JAVA
import java.util.*;
public class functions_16 {
    public static int min(int a,int b){
        int min= Math.min(a,b);
        System.out.println("THE MINIMUM OF TWO NUMBERS "+a+ " AND "+b+ " IS: "+min);
        return min;
    }
    public static int max(int a,int b){
        int max=Math.max(a,b);
        System.out.println("THE MAXIMUM OF TWO NUMBERS "+a+ " AND "+b+ " IS:"+max);
        return max;
    }
    public static int power(int a,int b){
        int power=(int)(Math.pow(a,b));
        System.out.println(+a+" RAISED TO THE POWER "+b+" IS EQUALS TO :"+power);
        return power;
    }
    public static int sqrt(int n){
        int sqrt_n=(int)(Math.sqrt(n));
        System.out.println("THE SQUARE ROOT OF "+n+" EQUALS TO: "+sqrt_n);
        return sqrt_n;
        
    }
    public static int absolute(int num){
        int abs=(int)Math.abs(num);
        System.out.println("THE RELATIVE OR THE ABSOLUTE VALUE FOR THE NUMBER "+num+" IS EQUALS TO: "+abs);
        return abs;
    }

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER THE VALUE FOR a:");
        int a=sc.nextInt();
        System.out.println("ENTER THE VALUE FOR b:");
        int b=sc.nextInt();
        System.out.println("ENTER THE VALUE OF NUMBER FOR GETTING ITS ABSOLUTE num:");
        int num=sc.nextInt();
        min(a,b);
        max(a,b);
        power(a,b);
        sqrt(a);
        sqrt(b);
        absolute(num);

    }
    
}
