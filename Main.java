import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int myNumber = (int)(Math.random()*100) + 1;
        int userNumber;

        do {
            try {
                System.out.println("Guess The Number (1-100) : ");
                userNumber = sc.nextInt();

                if (userNumber < 1 || userNumber > 100) {
                    System.out.println("Please enter a number between 1 and 100.");
                    continue;
                }
                else if (userNumber == myNumber) {
                    System.out.println("WOOHOO! IT'S CORRECT!");
                    break;
                } else if (userNumber > myNumber) {
                    System.out.println("Your Number is Too Large!");
                } else if (userNumber < myNumber) {
                    System.out.println("Your Number is Too Small!");
                }
            } catch (InputMismatchException string) {
                System.out.println("Please enter an Integer.");
                sc.next();
            }
        } while(true);

            System.out.println("My Number was : " + myNumber);
            sc.close();
    }
}
