
import java.util.Scanner;

public class DifferentTypesOfInput {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        // Write your program here
        
        // Ask for a string
        System.out.println("Give a string:");
        String text = scan.nextLine();
        // an integer
        System.out.println("Give an integer:");
        int integer = Integer.valueOf(scan.nextLine());
        // a float
        System.out.println("Give a double:");
        double floatingPoint = Double.valueOf(scan.nextLine());
        // and a boolean
        System.out.println("Give a boolean:");
        boolean trueOrFalse = Boolean.valueOf(scan.nextLine());
        
        // Output it all
        String outputText = "You gave the ";
        System.out.println(outputText + "string " + text);
        System.out.println(outputText + "integer " + integer);
        System.out.println(outputText + "double " + floatingPoint);
        System.out.println(outputText + "boolean " + trueOrFalse);

    }
}
