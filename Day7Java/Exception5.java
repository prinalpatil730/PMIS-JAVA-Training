
public class Exception5 {
    public static void main(String[] args) {

        int balance = 5000;
        int withdrawal = 7000;

        try {
            if (withdrawal > balance) {
                throw new IllegalArgumentException(
                    "Insufficient balance!"
                );
            }

            balance = balance - withdrawal;

            System.out.println("Withdrawal successful.");
            System.out.println("Remaining balance: " + balance);

        } catch (IllegalArgumentException e) {
            System.out.println("Transaction failed: " + e.getMessage());
        }

        System.out.println("Program completed.");
    }
}
