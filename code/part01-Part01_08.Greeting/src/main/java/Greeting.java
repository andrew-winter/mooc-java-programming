
import java.util.Scanner;

public class Greeting {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Write your program here
        // Prompt user for their name
        System.out.println("What's your name?");
        
        // Assign user input to variable
        String message = scanner.nextLine();
        
        System.out.println("Hi " + message);

    }
}
