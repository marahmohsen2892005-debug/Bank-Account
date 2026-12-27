/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Marah Mohsen
 * 
 */
public class Main {
    

    public static void main(String[] args) {
        BankAccount account = new BankAccount("Marah", 12345, 1500.0);

        account.deposit(300.0);
        account.withdraw(250.0);

        double interest = account.calculateInterest(4.0);

        account.displayAccountInfo(interest);
    }
    
}
