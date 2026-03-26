package View;

import java.util.Scanner;

public class RetailerView {
    Scanner scan = new Scanner(System.in);

    public int showMenu() {
        System.out.println("\nRetailer Menu:");
        System.out.println("1. Watch List of Auctions");
        System.out.println("2. Place A Bid");
        System.out.println("3. View My Bids");
        System.out.println("4. Rate Closed Bids");
        System.out.println("5. View Completed Bids");
        System.out.println("6. Back to Main Menu");

        int choice = Integer.parseInt(scan.nextLine());

        if (choice < 1 || choice > 6) {
            System.out.println("Wrong choice");
            return -1;
        } else if (choice == 6) {
            System.out.println("Returning to Main Menu.....");
        }
        return choice;
    }
}
