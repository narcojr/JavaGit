import java.util.Scanner;
public class GuessingGame {
    private int secretNumber;

    public GuessingGame(){
        secretNumber = 67;
    }
    public void startGame() {
        System.out.println("SCATTER STUDENT EDITION");
        System.out.println("MANALO NA NANG 1M PESOS!");
        Scanner scanner = new Scanner(System.in);
        int guess;

        System.out.println("Guess the secret number 1-100 to win 1M pesos!, if want to exit type 0 : ");

        while (true){
            System.out.print("Enter your guess: ");
            guess = scanner.nextInt();

            if (guess == 0){
                System.out.println("exited the game.");
                break;
            } else if (guess == secretNumber){
                System.out.println("yey you got it right, YOU WIN 1M PESOS");
                break;
            }else { System.out.println("WRONG, 100 PESOS TO PLAY AGAIN");
            }
        }
        scanner.close();
    }
}