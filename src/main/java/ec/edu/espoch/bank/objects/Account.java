
package ec.edu.espoch.bank.objects;

public class Account {
    protected float balance;
    protected int numberDeposits =0;
    protected int numberWithdrawals =0;
    protected float anualInterestRate;
    protected float monthlyFee=0;

    public Account(float balance, float anualInterestRate) {
        this.balance = balance;
        this.anualInterestRate = anualInterestRate;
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
