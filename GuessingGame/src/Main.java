import java.util.Scanner;
import java.util.Random;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int target = random.nextInt(100) + 1;
        System.out.println(target);
        boolean running = true;
        int maxAttempt = 10;
        int attempt = 0;

        while(running){
            int remainingAttempt = maxAttempt - attempt;
            System.out.println("You only have " + remainingAttempt+" remaining attempts");
            if(attempt<maxAttempt){
                int guess = sc.nextInt();
                if(guess<target){
                    System.out.println("Higher!");
                } else if (guess>target) {
                    System.out.println("Lower!");
                }else {
                    System.out.println("You win!");
                    running = false;
                }
                attempt++;
            }else {
                System.out.println("You have reached the maximum attempt!");
                System.out.println("GAME OVER!");
                running = false;
            }

        }
        sc.close();
    }
}