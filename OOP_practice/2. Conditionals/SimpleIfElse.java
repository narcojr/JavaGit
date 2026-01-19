import java.util.Scanner;

public class SimpleIfElse {
   public static void main(String[] args){
        Scanner g = new Scanner(System.in);
        int grd; 
        
        System.out.print("Enter Number");
        grd = g.nextInt();

        if(grd >= 75)
            System.out.println("Passed");
        else 
            System.out.println("Failed");
            
        g.close();    
   }
}
