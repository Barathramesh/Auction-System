package Controller;

import Model.User;
import View.FarmerView;
import View.MainView;

public class FarmerController {
    public FarmerView view = new FarmerView();
    public ProductController productController;
    public BidController bidController;

    public FarmerController(BidController controllerBid) {
        this.bidController = controllerBid;
        this.productController = new ProductController();
    }


    public void showMenu(User user, MainView mainView) {
        while(true){
            int choice = view.showFarmerView();

            switch (choice){
                case 1:
                    productController.createProduct(user);
                    break;
                case 2:
                    bidController.createBid(user, mainView);
                    break;
                case 3:
                    bidController.viewMyCreatedBids(user);
                    break;
                case 4:
                    bidController.viewABid();
                    break;
                case 5:
                    bidController.viewCompletedBidsForFarmer(user);
                    break;
                case 6:
                    return;
                default:
                    break;
            }
        }
    }
}
