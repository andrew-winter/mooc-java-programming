
import java.util.Scanner;

public class Message {

    public static void main(String[] args) {
        // Tool to read user input named scanner
        Scanner scanner = new Scanner(System.in);

        System.out.println("Write a message:");
        
        // Read the string and assign it to program memory
        String message = scanner.nextLine();
        
        System.out.println(message);

    }
}
