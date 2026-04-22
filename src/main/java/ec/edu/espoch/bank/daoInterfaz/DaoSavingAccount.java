
package ec.edu.espoch.bank.daoInterfaz;

public interface DaoSavingAccount {
    public boolean deposit(float  value);
    public boolean withdraw(float value);
    public boolean monthlyStatement();
    public void print();
}
