package com.kolli.practice.oop;
public class BankAccount {
    private double balance;
    public BankAccount(double opening){ if(opening<0) throw new IllegalArgumentException("opening balance"); balance=opening; }
    public synchronized void deposit(double amt){ if(amt<=0) throw new IllegalArgumentException("amount"); balance+=amt; }
    public synchronized void withdraw(double amt){ if(amt<=0||amt>balance) throw new IllegalArgumentException("insufficient funds"); balance-=amt; }
    public synchronized double getBalance(){ return balance; }
}
