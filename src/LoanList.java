import java.util.Vector;

public class LoanList {
    private final Vector<Loan> loans;

    public LoanList() {
        this.loans = new Vector<>();
    }

    public void addItem(Loan loan) {
        loans.add(loan);
        System.out.print("Loan added with customer name: " + loan.getCustomer().getFirstName() + " " + loan.getCustomer().getLastName() + "\n");
    }

    public void deleteItem(Loan loan){
        boolean removed = loans.remove(loan);
        if (removed) {
            System.out.println("Loan deleted successfully.");
        } else {
            System.out.println("Loan not found. Deletion failed.");
        }

    }

    public void updateItem(Loan oldLoan, Loan newLoan) {
        int index = loans.indexOf(oldLoan);
        if (index != -1) {
            loans.set(index, newLoan);
            System.out.println("Loan updated successfully.");
        } else {
            System.out.println("Loan not found. Update failed.");
        }
    }

    public Loan searchItem(Person customer) {
        for (Loan loan : loans) {
            if (loan.getCustomer().equals(customer)) {
                return loan;
            }
        }
        return null;
    }

    public Vector<Loan> getAllLoans() {
        return new Vector<>(loans); // Return a copy to prevent modification of the original list
    }
}
