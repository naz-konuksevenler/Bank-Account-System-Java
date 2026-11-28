/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Casper
 */
public class BankAccount {
    
    private String accountNumber;
    private double balance;
    
    public BankAccount(String accountNumber, double balance){
        this.accountNumber = accountNumber;
        
        if(balance < 0){
            System.out.println("Balance cannot be negative!");
            this.balance = 0.0;
        }else{
            this.balance = balance;
        }
    }
    
    public void deposit(double amount){
        if(amount > 0){
            this.balance += amount;
        }
    }
    public String getAccountNumber(){
        return accountNumber;
    }
    public void setAccountNumber(String accountNumber){
        this.accountNumber = accountNumber;
    }
    public double getBalance(){
        return balance;
    }
    public void setBalance(double balance){
        this.balance = balance;
    }
    
    public void withdraw(double amount){
        if(amount <= 0){
            System.out.println("Invalid amount");
        }
        else if(amount > this.balance){
            System.out.println("Insufficient balance!");
        }else{
            this.balance -= amount;
        }
    }
}
