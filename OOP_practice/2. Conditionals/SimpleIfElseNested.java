import java.util.Scanner;

public class SimpleIfElseNested {
    public static void main(String[] args){
        Scanner y = new Scanner(System.in);
        int year;
        System.out.print("Enter Year :: ");
        year = y.nextInt(); 

        if (year==1)
            System.out.println("Freshman");
        else if (year==2)
            System.out.println("Sophomore");
        else if (year==3)
            System.out.println("Junior");
        else if (year==4)
            System.out.println("Senior");
        else
            System.out.println("Invalid Year");

        y.close();
   }
}
