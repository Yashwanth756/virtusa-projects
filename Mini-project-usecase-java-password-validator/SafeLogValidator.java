import java.util.Scanner;

public class SafeLogValidator {
    public static boolean checkStrength(String input){
        boolean uppercaseFound = false;
        boolean digitFound = false;
        if (input.length() < 8) {
            System.out.println("Password must have at least 8 characters.");
            return false;
        }
        for (char c : input.toCharArray()){
            if (Character.isUpperCase(c)) uppercaseFound = true;
            if (Character.isDigit(c)) digitFound = true; 
            if (uppercaseFound && digitFound) break;  
        }

        if (!uppercaseFound) System.out.println("Include at least one uppercase letter.");
        if (!digitFound) System.out.println("Include at least one numeric digit.");
        return uppercaseFound && digitFound;
    }

    public static void main(String[] args) {
        Scanner inputReader = new Scanner(System.in);
        String userInput;
        boolean valid = false;
        while (!valid) {
            System.out.print("Create password: ");
            userInput = inputReader.nextLine();
            valid = checkStrength(userInput);
            if (!valid) System.out.println("Invalid password. Try again.\n");
            
        }
        System.out.println("Password accepted successfully!");
        inputReader.close();
    }
}