package Model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public abstract class User {

    protected int userId;
    protected String userName;
    protected String password;
    public LocalDateTime created_at;
    public LocalDateTime updated_at;

    public User(int id, String userName, String password) {
        this.userId = id;
        this.userName = userName;
        this.password = password;
        this.created_at = LocalDateTime.now();
        this.updated_at = LocalDateTime.now();
    }

    public int getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public abstract String getUserType();

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", userName='" + userName + '\'' +
                ", userType=" + getUserType() +
                '}';
    }

    public static HashMap<Integer, User> users = new HashMap<>();
    static int userID = 1;

    public static void userInitialize(String username, String password, String userType) {
        int id = userID++;
        User user;
        if("FARMER".equals(userType)) {
            user = new Farmer(id, username, password);
        } else if("RETAILER".equals(userType)) {
            user = new Retailer(id, username, password);
        } else {
            return;
        }
        users.put(id, user);
    }

    public static List<User> getUsers() {
       return new ArrayList<>(users.values());
    }

    public static User login(int userId, String userType) {
        if(users.containsKey(userId)) {
            User user = users.get(userId);
            if(user.getUserType().equals(userType)) {
                return user;
            }
        }
        return null;
    }

    public static User getUser(int userId) {
        return users.get(userId);
    }
}
