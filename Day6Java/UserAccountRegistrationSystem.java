public class UserAccountRegistrationSystem {
    public static void main(String[] args) {

        System.out.println("Initial Users: " + UserAccount.getTotalUsers());

        UserAccount user1 = new UserAccount("Prinal");
        UserAccount user2 = new UserAccount("Diksha");
        UserAccount user3 = new UserAccount("Rahul");

        System.out.println("Username: " + user1.getUsername());
        System.out.println("Username: " + user2.getUsername());
        System.out.println("Username: " + user3.getUsername());

        System.out.println("Total Registered Users: "
                + UserAccount.getTotalUsers());
    }
}