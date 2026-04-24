import java.util.Scanner;

public class RegisterApp {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== User Registration ===");

        System.out.print("Enter Username: ");
        String username = input.nextLine();

        System.out.print("Enter Email: ");
        String email = input.nextLine();

        System.out.print("Enter Password: ");
        String password = input.nextLine();

        if(username.isEmpty() || email.isEmpty() || password.isEmpty()) {
            System.out.println("All fields are required!");
        } else {
            System.out.println("Registration Successful!");
        }
    }
}