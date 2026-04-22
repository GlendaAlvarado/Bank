/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.bank.daoInterfaz;

public interface DaoCheckingAccount {
    public boolean deposit(float  value);
    public boolean withdraw(float value);
    public boolean monthlyStatement();
    public void print();
}
