package Model;


public class Retailer extends User {
    
    public Retailer(int id, String userName, String password) {
        super(id, userName, password);
    }

    @Override
    public String getUserType() {
        return "RETAILER";
    }

    @Override
    public String toString() {
        return "Retailer{" +
                "userId=" + userId +
                ", userName='" + userName + '\'' +
                ", userType=" + getUserType() +
                ", created_at=" + created_at +
                '}';
    }
}
