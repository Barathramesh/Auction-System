package Model;

public class Farmer extends User {
    
    public Farmer(int id, String userName, String password) {
        super(id, userName, password);
    }

    @Override
    public String getUserType() {
        return "FARMER";
    }

    @Override
    public String toString() {
        return "Farmer{" +
                "userId=" + userId +
                ", userName='" + userName + '\'' +
                ", userType=" + getUserType() +
                ", created_at=" + created_at +
                '}';
    }
}
