package View;

import Model.BidOffer;
import Model.Bidding;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class BidView {

    private Scanner scanner = new Scanner(System.in);

    public int getProductId() {
        System.out.println("Enter product id to start the Bidding.");
        return Integer.parseInt(scanner.nextLine());
    }

    public LocalDateTime getClosed_at() {
        System.out.println("Enter close date and time (yyyy-MM-dd HH:mm):");
        String input = scanner.nextLine();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return LocalDateTime.parse(input, formatter);
    }


    public int getBidId() {
        System.out.println("Enter Bid ID to place your bid:");
        return Integer.parseInt(scanner.nextLine());
    }

    public double getQuotedAmount() {
        System.out.print("Enter your quoted amount: ");
        return Double.parseDouble(scanner.nextLine());
    }

    public void printABidding(Bidding bidding) {
        System.out.println("\nAuction Details are Listed Below");
        System.out.println("Bid ID: " + bidding.getBid_id());
        System.out.println("Farmer ID: " + bidding.getUser_id());
        System.out.println("Product ID: " + bidding.getProduct_id());
        System.out.println("Created At: " + bidding.getCreated_at());
        System.out.println("Closes At: " + bidding.getFormattedClosureTime());
        System.out.println("Status: " + bidding.getBidStatus());
        System.out.println("Closes at: " + bidding.getFormattedClosureTime());
    }

    public int getRating() {
        System.out.print("Rate this transaction (1-5): ");
        return Integer.parseInt(scanner.nextLine());
    }

    public String getRatingDescription() {
        System.out.print("Enter rating description: ");
        return scanner.nextLine();
    }

    public void displayRatingSubmitted() {
        System.out.println("\nRating and description submitted successfully!");
    }

    public void error() {
        System.out.println("\nYou have not placed any bids yet!");
    }

    public void success() {
        System.out.println("\nThe Bid was successfully placed!");
    }

    public void printMsg(int size) {
        System.out.println("\nYour Total Bids are: " + size);
    }

    public void printMyBids(BidOffer offer, double productPrice, double highestAmount, boolean isWinning, String closureTime) {
        String status = isWinning ? "WINNING BID" : "Active";
        System.out.println("\nOffer ID: " + offer.getOffer_id() + " | Auction ID: " + offer.getBid_id());
        System.out.println("Product Price: " + productPrice + " | Your Bid: " + offer.getBid_amount());
        System.out.println("Current Highest Bid: " + highestAmount + " | Status: " + status);
        System.out.println("Closes at: " + closureTime);
    }

    public void nobidID() {
        System.out.println("No Bid ID found!");
    }

    public void nobid() {
        System.out.println("\nNo bids received yet on this auction");
    }

    public void nobiddings() {
        System.out.println("\nYou have not created any bids yet!");
    }


    public void descx(double productPrice, Bidding bidding) {
        System.out.println("\nProduct Base Price:" + productPrice);
        System.out.println("Closes at: " + bidding.getFormattedClosureTime());
    }

    public void print(String retailerName, BidOffer offer, boolean isWinning) {
        String status = isWinning ? "LEADING BID" : "Active";
        System.out.println("\nRetailer: " + retailerName + " ID: " + offer.getRetailer_id());
        System.out.println("Offer ID: " + offer.getOffer_id() + " | Bid Amount: " + offer.getBid_amount());
        System.out.println("Bid Time: " + offer.getCreated_at() + " | Status: " + status);
    }

    public void printAllBids(int s) {
        System.out.println("\nTotal Number of Bids: " + s);
    }

    public void printAllBids(double productPrice, double highestAmount, Bidding bid) {
        System.out.println("Bid ID: " + bid.getBid_id() + " | Product ID: " + bid.getProduct_id() +
                " | Product Price: " + productPrice + " | Highest Bid: " + highestAmount + " | Status: " + bid.getBidStatus());
    }

    public void printYourBids(int size) {
        System.out.println("\nYour total bids are: " + size);
    }

    public void printYourBids(Bidding bid, double productPrice, double highestAmount, int winnerRetailerId) {
        System.out.println("Bid ID: " + bid.getBid_id() + " | Product ID: " + bid.getProduct_id() +
                " | Product Price: " + productPrice + " | Highest Bid: " + highestAmount + " | Highest Bidder ID: " +
                winnerRetailerId + " | Status: " + bid.getBidStatus());
    }

    public void offersToRate(BidOffer offer) {
        System.out.println("Offer ID: " + offer.getOffer_id() + " | Amount: " + offer.getBid_amount());
    }

    public void noWin() {
        System.out.println("\nNo winning bids to rate!");
    }

    public void noAuction() {
        System.out.println("\nNo completed auctions yet!");
    }

    public void printWinners(Bidding bid, double basePrice, double finalPrice, String winnerName, BidOffer winningOffer) {
        System.out.println("\nAuction ID: " + bid.getBid_id() + " | Product ID: " + bid.getProduct_id());
        System.out.println("  Base Price: " + basePrice + " | Final Price: " + finalPrice);
        System.out.println("  Winner: " + winnerName + " ID: " + winningOffer.getRetailer_id());
        System.out.println("  Closed At: " + bid.getClosed_at());
        
        if(bid.getRating() > 0) {
            System.out.println("  Rating: " + bid.getRating() + "/5 | Description: " + bid.getDesc());
        }
    }

    public void printWinOrLose(Bidding bid, double basePrice, double finalPrice, BidOffer offer, boolean isWinner) {
        String result = isWinner ? "WON" : "LOST";
        System.out.println("\nAuction ID: " + bid.getBid_id() + " | Product ID: " + bid.getProduct_id() + " | " + result);
        System.out.println("Base Price: " + basePrice + " | Final Price: " + finalPrice);
        System.out.println("Your Bid: " + offer.getBid_amount() + " | Closed At: " + bid.getClosed_at());
    }
}
