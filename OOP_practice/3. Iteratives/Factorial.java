/* Program that accept integer input,
and display its Factorial value

Examples:

Enter Number: 4
Factorial = 24                  (1 x 2 x 3 x 4)

Enter Number: 5
Factorial = 120                 (1 x 2 x 3 x 4 x 5)
*/

import java.util.*;
public class Factorial{
  public static void main(String[] args){
    Scanner s = new Scanner(System.in);
    int num, factorial = 1;

    System.out.print("Enter Number :: ");
    num = s.nextInt();

    for (int i = 1; i <= num; i++) {
      factorial = factorial * i;
    }

    System.out.println("Factorial = " + factorial);
    s.close();
  }
}