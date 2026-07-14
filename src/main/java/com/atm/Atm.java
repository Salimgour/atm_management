package com.atm;

public interface Atm {

    void createAccount();
    void depositAmount();
    void withdrawAmount();
    void checkBalance(); // new 
    void displayAccountDetails(); // new 
    void updateAccount();
    void transferAmount();
}
