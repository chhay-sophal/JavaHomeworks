public class Fixed extends BankAccount {
    private double interestRate;
    private String startDate;
    private String endDate;

    public Fixed() {}

    public Fixed(double interestRate, String startDate, String endDate) {
        this.interestRate = interestRate;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public void deposit(double balance) {
        double remainBalance = this.getAccountBalance() - balance;
        if (remainBalance >= 0) {
            this.setAccountBalance(remainBalance);
        } else {
            System.out.print("Insufficient balance.");
        }
    }
}
