import java.util.Scanner;
public class RealEstate {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        double real_estate_value, real_estate_tax;

        System.out.print("\nEnter Real Estate Value => ");
        real_estate_value = s.nextDouble();

        if (real_estate_value < 250001.00){
           real_estate_tax = real_estate_value * 0.05;
        } else if  ((real_estate_value >= 250001.00) && (real_estate_value <= 500000.00)){
           real_estate_tax = real_estate_value * 0.10;
        } else {
           real_estate_tax = real_estate_value * 0.15;
        }

        System.out.println("Real Estate Tax = " + real_estate_tax);
        s.close();
    }
}
