import java.util.Scanner;

class ExpenditureTracker {
    private String userName;
    private double monthlyIncome;
    private double totalExpenses;
    private double remainingBalance;

    public ExpenditureTracker(String userName, double monthlyIncome) {
        this.userName = userName;
        this.monthlyIncome = monthlyIncome;
        this.totalExpenses = 0;  
        this.remainingBalance = monthlyIncome; 
    }

    public void addExpense(double amount) {
        totalExpenses += amount;
        calculateBalance();  
    }

    public void calculateBalance() {
        remainingBalance = monthlyIncome - totalExpenses;
    }

   
    public void displayReport() {
    	System.out.println("penitta -urk24cs1257");
        System.out.println("\n------ Expenditure Report ------");
        System.out.println("User Name       : " + userName);
        System.out.println("Monthly Income  : " + monthlyIncome);
        System.out.println("Total Expenses  : " + totalExpenses);
        System.out.println("Remaining Balance : " + remainingBalance);

        if (remainingBalance >= 0) {
            System.out.println("Status          : You are within your budget.");
        } else {
            System.out.println("Status          : You have overspent!");
        }
    }
}
public class INCOMEDETAILS {

	public static void main(String[] args) {
		
        Scanner sc = new Scanner(System.in);

      
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter your monthly income: ");
        double income = sc.nextDouble();

        ExpenditureTracker tracker = new ExpenditureTracker(name, income);

        char choice;
        do {
            System.out.print("Enter expense amount: ");
            double expense = sc.nextDouble();
            tracker.addExpense(expense);

            System.out.print("Do you want to add another expense? (y/n): ");
            choice = sc.next().charAt(0);

        } while (choice == 'y' || choice == 'Y');

        tracker.displayReport();

        sc.close();


	}

}
