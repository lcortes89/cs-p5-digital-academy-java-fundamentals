package org.factoriaf5.oop.encapsulation;

public class BankAccount {
    
    private String owner;
    private double balance;

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    // Métodos para modificar los atributos
    public void depositar(double amount) {
        if (amount > 0) {
            balance += amount;
            // System.out.println("Depósito realizado. Saldo actual: " + balance);
        } else {
            System.out.println("Cantidad inválida para depositar.");
        }
    }

}
