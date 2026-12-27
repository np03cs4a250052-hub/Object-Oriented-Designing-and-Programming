package Tutorial3;
class BankAccount{
	private int accountNumber;
	private double bankBalance;

int getaccountNumber() {
	return accountNumber;
}
void setaccountNumber(int accountNumber) {
	this.accountNumber= accountNumber;
}
double getbankBalance() {
	return bankBalance;
}
void setbankBalance(double bankBalance) {
	if(	bankBalance >=0) {
	this.bankBalance = bankBalance;
    }
}
void deposit(double amount) {
	bankBalance = bankBalance + amount;
}
void withdraw(double amount) {
	if (amount<= bankBalance) {
		bankBalance = bankBalance - amount;
	}
	else {
		System.out.println("Insufficient balance");
	}
}

}
public class Task1 {
	public static void main(String[] args) {
		BankAccount b = new BankAccount();
		b.setaccountNumber(9768);
		b.setbankBalance(5000);
		b.deposit(3000);
		b.withdraw(70);
		 System.out.println("Account Number: " + b.getaccountNumber());
	        System.out.println("Balance: " + b.getbankBalance());
		
	}
	
}
