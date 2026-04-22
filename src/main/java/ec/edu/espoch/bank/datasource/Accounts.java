
package ec.edu.espoch.bank.datasource;

import ec.edu.espoch.bank.objects.Account;

public class Accounts {
    public boolean deposit(Account account, float  value){
       float newBalance =account.getBalance()+value;
       account.setBalance(newBalance);
        return true;
    }
    public boolean withdraw(float value){
        return true;
    }
    private float calculateInterest(){
        return 0.0F;
    }
    public boolean monthlyStatement(){
        return true ;
    }
    public void print(Account account){
        System.out.println("Saldo"+account.getBalance());
        System.out.println("Numero de Depositos: "+account.getNumberDeposits());
        System.out.println("Numero de retiros: "+account.getNumberWithdrawals());
        System.out.println("Tasa de interes anual: "+account.getAnualInterestRate());
        System.out.println("Cuota Mensual: "+account.getMonthlyFee());
        
    }
}
