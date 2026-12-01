class UserAccount {
    private String username;
    private static int totalUsers = 0;

    UserAccount(String username) {
        this.username = username;
        totalUsers++;
    }

    public String getUsername() {
        return username;
    }

    public static int getTotalUsers() {
        return totalUsers;
    }
}

public class Useracc {
    public static void main(String[] args) {

        UserAccount u1 = new UserAccount("Prinal");
        UserAccount u2 = new UserAccount("Diksha");
        UserAccount u3 = new UserAccount("Rahul");

        System.out.println("Username: " + u1.getUsername());
        System.out.println("Total Users: " + UserAccount.getTotalUsers());
    }
}