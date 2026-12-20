import java.time.LocalDate;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        LocalDate currentDate = LocalDate.now();

        // Create persons
        Person person1 = new Person("John", "Doe", "Male", "10/10/2000", "123 Main St", "0987654321");
        Person person2 = new Person("Jane", "Smith", "Female", "26/12/2001", "456 Oak St", "0123456789");

        // Create loans
        Loan loan1 = new Loan(person1, currentDate.toString(), 1000, 0.5, 5);
        Loan loan2 = new Loan(person2, currentDate.toString(), 15000, 0.25, 7);

        // Create loan list
        LoanList loanList = new LoanList();

        // Add loans to the list
        loanList.addItem(loan1);
        loanList.addItem(loan2);

        // Display all loans in the list
        List<Loan> allLoans = loanList.getAllLoans();
        for (Loan loan : allLoans) {
            System.out.println(loan);
        }

        // Search for a loan
        Person searchPerson = new Person("John", "Doe", "Male", "10/10/2000", "123 Main St", "0987654321");
        Loan foundLoan = loanList.searchItem(searchPerson);
        if (foundLoan != null) {
            System.out.println("Found loan: " + foundLoan);
        } else {
            System.out.println("Loan not found.");
        }

        // Update a loan
        Loan updatedLoan = new Loan(person1, loan1.getLoanDate(), 10000, 0.25, 7);
        loanList.updateItem(loan1, updatedLoan);

        // Display all loans after update
        List<Loan> updatedLoans = loanList.getAllLoans();
        for (Loan loan : updatedLoans) {
            System.out.println(loan);
        }

        // Delete a loan
        loanList.deleteItem(loan2);

        // Display all loans after deletion
        List<Loan> remainingLoans = loanList.getAllLoans();
        for (Loan loan : remainingLoans) {
            System.out.println(loan);
        }
    }
}