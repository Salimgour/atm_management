package com.atm;

import java.util.Scanner;

public class AtmMain {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		//menu driver program
		//infinite loop
		Atm atm=new AtmImplementation();

		while(true) {
			System.out.println("WELCOME TO ATM PROJECT");
			System.out.println("1.CREATE AN ACCOUNT\n2.DEPOSIT\n3.WITHDRAW\n"
					+ "4.CHECK BALANCE\n5.DISPLAY ACCOUNT DETAILS\n6.UPDATIONS\n"
					+ "7.TRANSFER AMOUNT\n8.EXIT");
			System.out.println("CHOOSE AN OPTION : ");
			int choice=scanner.nextInt();
			switch(choice) {
			case 1://create an account
				atm.createAccount();
				break;
			case 2://deposit
				atm.depositAmount();
				break;
			case 3://withdraw
				atm.withdrawAmount();
				break;
				
			case 4: // check balance
			    atm.checkBalance();
			    break;
				//........
			    // new add
			case 5:
			    atm.displayAccountDetails();
			    break;
			case 6:  // updations
			    atm.updateAccount();
			    break;
			case 7:
				/*
				 * amount-----from which account---accno and pin----------deduct amount
				 * to which account to send---details accno and phono-----add amount
				 */
				break;
			case 8:
				System.out.println("THANK YOU");
				System.exit(0);//stop the execution
				break;
			default :
				try {
					throw new InvalidChoiceException("ENTER VALID OPTION..");
				}catch(InvalidChoiceException e) {
					e.printStackTrace();
				}
			}
		}
		// acc no. 1 , pin 32431

	}
}
