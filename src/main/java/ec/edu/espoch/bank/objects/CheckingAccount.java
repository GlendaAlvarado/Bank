
package ec.edu.espoch.bank.objects;

public class CheckingAccount extends Account{
    public float overdraft =0;

    public CheckingAccount(float balance, float anualInterestRate) {
        super(balance, anualInterestRate);
    }

    public float getOverdraft() {
        return overdraft;
    }
    public void setOverdraft(float overdraft) {
        this.overdraft = overdraft;
    }

    public float getBalance() {
        return balance;
    }

    public void setBalance(float balance) {
        this.balance = balance;
    }

    public int getNumberDeposits() {
        return numberDeposits;
    }

    public void setNumberDeposits(int numberDeposits) {
        this.numberDeposits = numberDeposits;
    }

    public int getNumberWithdrawals() {
        return numberWithdrawals;
    }

    public void setNumberWithdrawals(int numberWithdrawals) {
        this.numberWithdrawals = numberWithdrawals;
    }

    public float getAnualInterestRate() {
        return anualInterestRate;
    }

    public void setAnualInterestRate(float anualInterestRate) {
        this.anualInterestRate = anualInterestRate;
    }

    public float getMonthlyFee() {
        return monthlyFee;
    }

    public void setMonthlyFee(float monthlyFee) {
        this.monthlyFee = monthlyFee;
    }
    
    
}
