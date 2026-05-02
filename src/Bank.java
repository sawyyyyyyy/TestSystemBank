public class Bank {

    public String bankWithdrawal(int balance, int amount) {

        if (amount <= 0) {
            return "Error: Invalid amount";
        }

        if (amount > balance) {
            return "Error: Insufficient balance";
        }

        return "Success: Withdrawal completed";
    }
}