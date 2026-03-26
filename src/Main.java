import Controller.UserController;
import View.MainView;

public class Main {
    public static void main(String[] args) {
        MainView mv = new MainView();
        UserController userController = new UserController(mv);

        userController.userInitialize();
        userController.display();

        mv.maindisplay();

        while(true) {
            try {
                int choice = mv.loginMenu();

                if (choice == -1) {
                    continue;
                }

                int id = mv.getUserId();

                String userType = switch (choice) {
                    case 1 -> "FARMER";
                    case 2 -> "RETAILER";
                    default -> null;
                };

                if (userType != null) {
                    userController.login(id, userType);
                }
            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }
        }
    }
}