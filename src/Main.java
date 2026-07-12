import java.util.Scanner;

class work {

    // ANSI Colours
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String CYAN = "\u001B[36m";
    public static final String purple = "\u001B[35m" ;

    private double balance;

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public Double getBalance() {
        return this.balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.println(work.CYAN + "======================================");
            System.out.println(GREEN + " Deposit Successful!" + RESET);
            System.out.println(YELLOW + " Current Balance: ₹" + getBalance() + RESET);
            System.out.println(work.CYAN + "======================================");
        } else {
            System.out.println(work.CYAN + "======================================");
            System.out.println(RED + " Invalid Deposit Amount!" + RESET);
            System.out.println(work.CYAN + "======================================");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println(work.CYAN + "======================================");
            System.out.println(RED + " Invalid Withdrawal Amount!" + RESET);
            System.out.println(work.CYAN + "======================================");
        } else if (this.balance >= amount) {
            this.balance -= amount;
            System.out.println(work.CYAN + "======================================");
            System.out.println(GREEN + " Withdrawal Successful!" + RESET);
            System.out.println(YELLOW + " Current Balance: ₹" + getBalance() + RESET);
            System.out.println(work.CYAN + "======================================");
        } else {
            System.out.println(work.CYAN + "======================================");
            System.out.println(RED + "Withdrawal Failed! Insufficient Balance." + RESET);
            System.out.println(YELLOW + "Current Balance: ₹" + getBalance() + RESET);
            System.out.println(work.CYAN + "======================================");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        int choice;
        work a = new work();
        Scanner sc = new Scanner(System.in);

        boolean isRunning = true;

        while (isRunning) {

            System.out.println();
            System.out.println(work.purple + "======================================");
            System.out.println("          BANKING PROGRAM");
            System.out.println("======================================" + work.RESET);
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Show Balance");
            System.out.println("4. Exit");
            System.out.print("Enter Your Choice (1-4): ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Amount to Deposit: ₹");
                    double depAmount = sc.nextDouble();
                    a.deposit(depAmount);
                    break;

                case 2:
                    System.out.print("Enter Amount to Withdraw: ₹");
                    double withAmount = sc.nextDouble();
                    a.withdraw(withAmount);
                    break;

                case 3:
                    System.out.println(work.CYAN + "======================================" + work.RESET);
                    System.out.println(work.YELLOW + "Your Balance: ₹" + a.getBalance() );
                    System.out.println(work.CYAN + "======================================" + work.RESET);
                    break;

                case 4:
                    isRunning = false;
                    System.out.println(work.GREEN + "Thank You for Using Our Banking Program! " + work.RESET);
                    break;

                default:
                    System.out.println(work.RED + " Please Enter a Valid Choice (1-4)." + work.RESET);
            }
        }

        sc.close();
    }
}