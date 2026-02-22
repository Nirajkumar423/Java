public class BankAccount {
    String name;
    int accNumber;
    double balance;
    static int totalAccount = 0;

    public BankAccount() {
        name = "Unknown";
        balance = 0.0;
    }

    public BankAccount(String n, double iv) {
        name = n;
        balance = iv;
        totalAccount++;

        System.out.println("Account created: " + n + " | Balance: " + iv);
    }

    public void deposit(double amount) {
        
    }
    public static void main() {

    }
}