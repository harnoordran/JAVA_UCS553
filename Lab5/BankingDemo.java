

import java.util.Scanner;

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String msg) {
        super(msg);
    }
}

class InvalidAmountException extends Exception {
    public InvalidAmountException(String msg) {
        super(msg);
    }
}

class AccountNotFoundException extends Exception {
    public AccountNotFoundException(String msg) {
        super(msg);
    }
}

class Banking {

    double balance;
    int accNumber;

    public Banking(int accNo, double bal) {
        balance = bal;
        accNumber = accNo;
    }

    public void deposit(double amt) throws InvalidAmountException {
        if (amt <= 0) {
            throw new InvalidAmountException("Amount need to be greater thean Zero!");
        }
        balance += amt;
        System.out.println("Deposite successfully!");
        System.out.println("Current Balance:" + balance);
    }

    public void withdraw(double amt) throws InvalidAmountException, InsufficientBalanceException {
        if (amt <= 0) {
            throw new InvalidAmountException("Amount need to be greater thean Zero!");
        }
        if (balance < amt) {
            throw new InsufficientBalanceException("Not sufficient balance!");
        }
        balance -= amt;
        System.out.println("Withdraw successfully!");
        System.out.println("Current balance :" + balance);
    }
}

public class BankingDemo {

    // This method demonstrates exception propagation
    static void performTransaction(
            Banking account,
            int choice)
            throws InvalidAmountException, InsufficientBalanceException {

        // double amount = sc.nextDouble();
        
        // } else {
        //     System.out.println("Invalid choice.");
        // }
         Scanner sc = new Scanner(System.in);

        if(choice != 1 && choice != 2){
            System.out.println("Invalid choice.");
        }
        else{
            System.out.println("Enter the amount: ");
            double amount = sc.nextDouble();

            if (choice == 1) {
            account.deposit(amount);
        } else if (choice == 2) {
            account.withdraw(amount);
        }
    }}

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Predefined accounts
        Banking acc1 = new Banking(101, 5000);
        Banking acc2 = new Banking(102, 10000);
        Banking acc3 = new Banking(103, 7500);

        try {

            // Ask for account number
            System.out.print("Enter account number: ");
            int accNo = sc.nextInt();

            Banking selectedAccount = null;

            // Find account
            if (accNo == acc1.accNumber) {
                selectedAccount = acc1;
            } else if (accNo == acc2.accNumber) {
                selectedAccount = acc2;
            } else if (accNo == acc3.accNumber) {
                selectedAccount = acc3;
            } else {
                throw new AccountNotFoundException("Account number " + accNo + " not found.");
            }

            System.out.println(
                    "Account found!");

            System.out.println(
                    "Current Balance = " + selectedAccount.balance);

            // Display menu
            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            
            
            // Perform transaction
            performTransaction(selectedAccount, choice);
        } catch (AccountNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InvalidAmountException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InsufficientBalanceException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}