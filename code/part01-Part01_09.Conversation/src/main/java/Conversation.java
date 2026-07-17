
import java.util.Scanner;

public class Conversation {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Write your program here
        System.out.println("Greetings! How are you doing?");
        String firstresponse = scanner.nextLine();
        //System.out.println(firstresponse);
        System.out.println("Oh, how interesting. Tell me more!");
        String secondresponse = scanner.nextLine();
        //System.out.println(secondresponse);
        System.out.println("Thanks for sharing!");

    }
}
