import java.util.*;
public class UserBankAccount {
    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the total amount in this bank account : ");
        int total = sc.nextInt();
        ATM atm = new ATM(total);
        System.out.println("Welcome to ATM!!!");
        System.out.println("Enter the choice of action you want to perform");
        System.out.println("1. Withdraw amount");
        System.out.println("2. Deposit amount");
        System.out.println("3. Check balance");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        while(true) {
            System.out.print("Enter the choice of action you want to perform : ");
            int ch = sc.nextInt();
            switch(ch) {
                case 1:
                    System.out.print("Enter the amount you want to withdraw : ");
                    int val = sc.nextInt();
                    int amt = atm.checkBalance();
                    if(val<=0) {
                        System.out.println("Invalid withdrawal amount");
                    }
                    else if(val<=amt && amt>0) {
                        atm.withdraw(val);
                        System.out.println("Amount withdrawal successful!");
                        System.out.print("Remaining balance amount after withdrawal : "+atm.checkBalance());
                        System.out.println();
                    }
                    else {
                        System.out.println("Amount withdrawal failed!");
                        System.out.println("Insufficient balance amount");
                    }
                    break;
                case 2:
                    System.out.print("Enter the amount you want to deposit : ");
                    int value = sc.nextInt();
                    int amount = atm.checkBalance();
                    if(value<=0) {
                        System.out.println("Invalid deposit amount");
                    
                    }
                    else if(value>50000) {
                        System.out.println("Amount deposit failed!");
                        System.out.println("Cannot deposit this much amount in a single transaction");
                    }
                    else if((value+amount)>1000000) {
                        System.out.println("Are you sure you want to deposit this amount?");
                        System.out.println("After deposit, the bank balance will exceed Rs. 10,00,000");
                        System.out.println("Enter [Y] to proceed or [N] to abort");
                        char decision = sc.next().charAt(0);
                        if(Character.toUpperCase(decision)=='Y') {
                            atm.deposit(value);
                            System.out.println("Amount deposit successful!");
                            System.out.print("Remaining balance amount after deposit : "+atm.checkBalance());
                            System.out.println();
                        }
                        else if(Character.toUpperCase(decision)=='N') {
                            System.out.println("Abort successful!");
                        }
                        else {
                            System.out.println("Invalid choice input...action aborted!");
                        }
                    }
                    else {
                        atm.deposit(value);
                        System.out.println("Amount deposit successful!");
                        System.out.print("Remaining balance amount after deposit : "+atm.checkBalance());
                        System.out.println();
                    }
                    break;
                case 3:
                    System.out.print("Account balance : "+atm.checkBalance());
                    System.out.println();
                    break;
                default :
                    System.out.println("Invalid input! Try again");
            }
            System.out.println();
            System.out.println("Do you want to continue?");
            System.out.println("Press [X] to exit... or anything else to continue");
            System.out.println();
            char x = sc.next().charAt(0);
            if(Character.toUpperCase(x)=='X') {
                System.out.println("Thank you for visiting!!");
                System.out.println();
                break;
            }
        }
        sc.close();
    }
}
