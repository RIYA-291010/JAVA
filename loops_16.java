// MULTIPLICATION TABLE FOR N BY GETTING THE INPUT OF N BY THE USER
import java.util.*;
public class loops_16 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER THE VALUE OF N : ");
        int n=sc.nextInt();
        for(int i=1;i<=10;i++){
            int ans= n*i;
            System.out.println(ans);
        }
        System.out.println("HERE IS THE MULTIPLICATION TABLE FOR "+n);
    }
    
}
