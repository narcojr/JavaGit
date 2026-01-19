import java.util.Scanner;
 
public class Q2_UniversityGradingSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int examScore, attendance;
        boolean extraCredit;
 
        System.out.print("Exam Score(0-100): ");
        examScore = input.nextInt();
 
        System.out.print("Enter the Number of meetings attended: ");
        attendance = input.nextInt();
 
        System.out.print("Did the student complete extra credit assignments? (true/false): ");
        extraCredit = input.nextBoolean();
 
        double attendancePercent = (attendance / 12.0) * 100;
        double finalScore = examScore * 0.80;
        double finalGrade = finalScore + (attendancePercent * 0.20);
        System.out.println();
        System.out.printf("Exam 80%%: %.2f%n", finalScore);
        System.out.printf("Attendance 20%%: %.2f%n", attendancePercent * 0.20);
 
        if (extraCredit) {
            finalGrade += 5;
        }
       
        System.out.println();
 
        if (finalGrade >= 60 && attendance >= 8) {
            System.out.printf("You passed! Your final grade is: %.2f%n", finalGrade);
        }    
     
            System.out.printf("Calculated Final Grade: %.2f%n", finalGrade);
   
        {
            System.out.println();
        }  
       
        if (finalGrade < 60 && attendance < 8) {
            System.out.println("Student Failed. ");
            System.out.println();
            System.out.println("You must complete extra credit assignments to pass.");
        }  
 
        if (finalGrade >= 90){
            System.out.println("You get an A Grade");
        } else if (finalGrade >= 80){
            System.out.println("You get a B Grade");
        } else if (finalGrade >= 70){
            System.out.println("You get a C Grade");
        } else if (finalGrade < 70){
            System.out.println("You get a F Grade");
        }
 
         
        input.close();
 
    }
}
 