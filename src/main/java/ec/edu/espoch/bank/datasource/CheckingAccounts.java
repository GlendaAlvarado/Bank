package ec.edu.espoch.bank.datasource;

import ec.edu.espoch.bank.daoInterfaz.DaoCheckingAccount;

public class CheckingAccounts extends Accounts implements DaoCheckingAccount{
    public boolean deposit(float  value){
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
    public void print(){
        
    }
}
