import java.util.Scanner;

class BankAccount{
    private
        String accountNumber;
        double balance;
    
    public
        BankAccount(String accNo, double bal){
            this.accountNumber = accNo;
            this.balance = bal;
        }

        void deposit(double amount){
            if(amount > 0){
                this.balance += amount;
            }
        }

        void withdraw(double amount){
            if(this.balance >= amount){
                this.balance -= amount;
            }else{
                System.out.println("Insufficient funds!");
            }
        }
        
        void displayDetails(){
            String formattedBalance = String.format("%.2f", balance, null);
            System.out.println("Account Number : " +accountNumber);
            System.out.println("Balance : " +formattedBalance);
        }
}

class Assignment1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String accNo = sc.nextLine();
        double balance = sc.nextDouble();
        sc.close();

        BankAccount newAccount = new BankAccount(accNo, balance);
        newAccount.deposit(5854);
        newAccount.withdraw(9437);
        newAccount.displayDetails();
    }
}