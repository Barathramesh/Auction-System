package Controller;

import Model.User;
import View.RetailerView;

public class RetailerController {
    public RetailerView retailerView = new RetailerView();
    public BidController bidController;

    public RetailerController(BidController controllerBid) {
        this.bidController = controllerBid;
    }

    public void showMenu(User user) {
        while (true) {
            int choice = retailerView.showMenu();

            switch (choice) {
                case 1:
                    bidController.viewAllBiddings();
                    break;
                case 2:
                    bidController.placeABid(user);
                    break;
                case 3:
                    bidController.viewMyPlacedBids(user);
                    break;
                case 4:
                    bidController.rateBid(user);
                    break;
                case 5:
                    bidController.viewCompletedBidsForRetailer(user);
                    break;
                case 6:
                    return;
                default:
                    break;
            }
        }
    }
}
