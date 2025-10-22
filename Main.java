import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("What is your name? ");
        String name = scanner.nextLine();
        
        System.out.println("Your name is " + name);
        
        System.out.println("How are you doing today?");
        String mood = scanner.nextLine();
        
        System.out.println("Okay you are " + mood + " today. Have a good rest of your day.");
        scanner.close();
    }
}
