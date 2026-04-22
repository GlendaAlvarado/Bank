
package ec.edu.espoch.bank.datasource;

import ec.edu.espoch.bank.daoInterfaz.DaoSavingAccount;

public class SavingAccounts extends Accounts implements DaoSavingAccount{
    @Override
    public boolean deposit(float  value){
        return true;
    }
    @Override
    public boolean withdraw(float value){
        return true;
    }
    @Override
    public boolean monthlyStatement(){
        return true ;
    }
    public void print(){
        
    }
}
