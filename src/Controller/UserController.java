package Controller;

import Model.Farmer;
import Model.Retailer;
import Model.User;
import View.MainView;
import java.util.List;

public class UserController {
    public BidController controllerBid = new BidController();
    public FarmerController farmerController = new FarmerController(controllerBid);
    public RetailerController retailerController = new RetailerController(controllerBid);
    MainView mainView;

    public UserController(MainView mainView) {
        this.mainView = mainView;
    }

    public void userInitialize() {
        User.userInitialize("Kavin","123","FARMER");
        User.userInitialize("Raju","123","FARMER");

        User.userInitialize("Ajay","123","RETAILER");
        User.userInitialize("Barath","123","RETAILER");
    }

    public void display() {
        List<User> users = User.getUsers();
        mainView.displayUsers(users);
    }

    public void login(int id, String userType) {
        User user = User.login(id, userType);

        if(user != null) {
            mainView.loginSucces();
            if(user instanceof Farmer) {
                farmerController.showMenu(user, mainView);
            } else if(user instanceof Retailer) {
                retailerController.showMenu(user);
            }
        } else {
            mainView.loginFailed();
        }
    }

}
