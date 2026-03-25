public class Account {
    private String AccountId ;
    private String fullName;
    private double balance;

    public Account(String accountId, String fullName, double balance) {
        AccountId = accountId;
        this.fullName = fullName;
        this.balance = balance;
    }

    public String getAccountId() {
        return AccountId;
    }

    public void setAccountId(String accountId) {
        AccountId = accountId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
