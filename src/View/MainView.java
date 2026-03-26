package View;

import Model.User;
import java.util.List;
import java.util.Scanner;

public class MainView {
    public Scanner scan =  new Scanner(System.in);

    public void maindisplay() {
        System.out.println("Welcome to Auction Platform");
    }

    public int loginMenu() {
        System.out.println("1. Farmer");
        System.out.println("2. Retailer");
        System.out.println("3. Admin");
        System.out.println("4. Exit");
        int choice = getChoice();

        if(choice != 1 && choice != 2 && choice != 3 && choice != 4){
            System.out.println("Wrong choice");
            return -1;
        } else if(choice == 4) {
            System.out.println("Exiting.....");
        }
        return choice;
    }

    public int getChoice() {
        System.out.println("Enter your choice:");
        return Integer.parseInt(scan.nextLine());
    }

    public int getUserId() {
        System.out.print("Enter your ID: ");
        return Integer.parseInt(scan.nextLine());
    }

    public void loginFailed() {
        System.out.println("\n Login Failed! Invalid ID or User Type mismatch.");
        System.out.println("Please try again.\n");
    }

    public void displayUsers(List<User> users) {
        for (User user : users) {
            System.out.println(user);
        }
    }

    public void loginSucces() {
        System.out.println("The Login has been successful.");
    }

    public void displaySuccess() {
        System.out.println("Successfully Created...");
    }
}
