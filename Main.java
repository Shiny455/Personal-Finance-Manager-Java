import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double balance = 0;
        while (true) {

            System.out.println("\n================================");
            System.out.println(" PERSONAL FINANCE MANAGER ");
            System.out.println("================================");
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View Balance");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter income amount: ");
                    double income = sc.nextDouble();
                    balance += income;
                    System.out.println("Income Added Successfully!");
                    break;

                case 2:
                    System.out.print("Enter expense amount: ");
                    double expense = sc.nextDouble();
                    balance -= expense;
                    System.out.println("Expense Added Successfully!");
                    break;

                case 3:
                    System.out.println("Current Balance: Rs." + balance);
                    break;
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}