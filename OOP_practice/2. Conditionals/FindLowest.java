
import java.util.Scanner;

public class FindLowest {
    public static void main(String[] args) {
        Scanner l = new Scanner(System.in);
        int num1, num2, num3, lowest;
        System.out.print("Enter First Number :: ");
        num1 = l.nextInt(); 
        System.out.print("Enter Second Number :: ");
        num2 = l.nextInt();
        System.out.print("Enter Third Number :: ");
        num3 = l.nextInt();



        System.out.println("Lowest Number is : " + lowest);
        l.close();
    }   
}
