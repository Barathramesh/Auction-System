package View;

public class FarmerView {
    private final MainView mv =  new MainView();


    public int showFarmerView() {
        System.out.println("\nFarmer Menu:");
        System.out.println("1. Add a Vegetable or Fruits into the system.");
        System.out.println("2. Create a Bid");
        System.out.println("3. View All Ongoing Bid");
        System.out.println("4. View A Particular Bid");
        System.out.println("5. View Completed Auctions");
        System.out.println("6. Back to Main Menu");

        int choice = mv.getChoice();

        if (choice < 1 || choice > 6) {
            System.out.println("Wrong choice");
            return -1;
        } else if (choice == 6) {
            System.out.println("Returning to Main Menu.....");
        }
        return choice;
    }
}
