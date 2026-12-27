public class WalletTest {
    public static void main(String[] args) {
        // Create two wallets
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0209876543", "4321");

        // 1. Valid and invalid deposit
        System.out.println("Valid deposit (2000): " + ama.deposit(2000));
        System.out.println("Invalid deposit (-100): " + ama.deposit(-100));

        // 2. Withdrawal with a wrong PIN
        System.out.println("Withdraw wrong PIN: " + ama.withdraw(200, "0000"));

        // 3. Successful withdrawal
        System.out.println("Withdraw 400 (valid): " + ama.withdraw(400, "1234"));

        // 4. Transfer between the wallets
        System.out.println("Transfer 500 to Kwame: " + ama.transfer(kwame, 500, "1234"));

        // 5. Withdrawal larger than the balance
        System.out.println("Withdraw > balance: " + ama.withdraw(10000, "1234"));

        // 6. Withdrawal that breaks the daily limit (5000.0)
        ama.deposit(6000);
        System.out.println("Withdraw 4200 (exceeds daily limit): " + ama.withdraw(4200, "1234"));

        // 7. PIN change
        System.out.println("Change PIN (invalid): " + ama.changePin("1234", "12a4"));
        System.out.println("Change PIN (valid): " + ama.changePin("1234", "5678"));

        // 8. Invalid phone number being caught
        try {
            new MoMoWallet("Invalid User", "1241234567", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone number: " + e.getMessage());
        }

        // Print both wallets at the end
        System.out.println("--- Final Wallets ---");
        System.out.println(ama + " | Transactions: " + ama.getTransactionCount());
        System.out.println(kwame + " | Transactions: " + kwame.getTransactionCount());
    }
}