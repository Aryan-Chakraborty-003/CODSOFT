public class ATM {

    private int amount;

    public ATM(int amount) {
        this.amount = amount;
    }

    public int checkBalance() {
        return amount;
    }

    public void withdraw(int val) {
        amount -= val;
    }

    public void deposit(int val) {
        amount += val;
    }
}
