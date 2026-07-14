package com.atm;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
/*
 * database-atm_management
 * table-account
 * account_number---primary key--string
 * name
 * phone_number
 * bank_name
 * email
 * pin
 * balance
 * ...........
 */
import java.util.Scanner;
public class AtmImplementation implements Atm{

	//connect with database
	public Connection createConnection() {
		String url="jdbc:postgresql://localhost:5432/atm_management";
		String dbUser="postgres";
		String dbPassword="root";
		Connection connection=null;
		try {
			//step 1
			Class.forName("org.postgresql.Driver");
			//step 2
			connection = DriverManager.getConnection(url, dbUser, dbPassword);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return connection;
	}

	Scanner scanner=new Scanner(System.in);
	//insert operation
	//take data from user----use jdbc and insert data
	@Override
	public void createAccount() {
		System.out.println("ENTER ACCOUNT NUMBER : ");
		String accountNumber = scanner.next();
		System.out.println("ENTER NAME : ");
		String name = scanner.next();
		System.out.println("ENTER EMAIL : ");
		String email = scanner.next();
		System.out.println("ENTER PHONE NUMBER : ");
		long phoneNumber = scanner.nextLong();
		System.out.println("ENTER PIN : ");
		int pin = scanner.nextInt();
		//balance=0.0
		System.out.println("ENTER BANK NAME : ");
		String bankName = scanner.next();
		Connection connection = createConnection();
		try {
			PreparedStatement insertPreparedStatement = connection.prepareStatement("INSERT INTO account VALUES(?,?,?,?,?,?,?)");
			insertPreparedStatement.setString(1, accountNumber);
			insertPreparedStatement.setString(2, name);
			insertPreparedStatement.setString(3, email);
			insertPreparedStatement.setLong(4, phoneNumber);
			insertPreparedStatement.setInt(5, pin);
			insertPreparedStatement.setDouble(6, 0.0);
			insertPreparedStatement.setString(7, bankName);

			int row=insertPreparedStatement.executeUpdate();//returns one int value---no of rows affected
			if(row!=0) 
				System.out.println("ACCOUNT CREATED SUCCESSFULLY,YOUR ACCOUNT NUMBER IS : "+accountNumber);
		}catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	//updating balance column
	@Override
	public void depositAmount() {
		System.out.println("ENTER AMOUNT TO BE DEPOSITED : ");
		double depositAmount=scanner.nextDouble();
		//for which account
		System.out.println("ENTER ACCOUNT NUMBER : ");
		String accountNumber = scanner.next();
		System.out.println("ENTER PIN : ");
		int pin = scanner.nextInt();

		Connection connection = createConnection();
		try {
			PreparedStatement updatePreparedStatement = connection.prepareStatement("UPDATE account SET balance=balance+? WHERE account_number=? and pin=?");
			updatePreparedStatement.setDouble(1, depositAmount);
			updatePreparedStatement.setString(2, accountNumber);
			updatePreparedStatement.setInt(3, pin);
			int rows = updatePreparedStatement.executeUpdate();
			if(rows!=0) {
				System.out.println("DEPOSITION DONE SUCCESSFULLY");
			}
			else {
				System.out.println("INVALID ACCOUNT NUMBER OR PIN");
			}	
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

	}

	/*
	 * amount <balance-------insufficient balnce
	 * acccno & pin----------invalid accno & pin
	 */
	@Override
	public void withdrawAmount() {
		//for which account
		System.out.println("ENTER ACCOUNT NUMBER : ");
		String accountNumber = scanner.next();
		System.out.println("ENTER PIN : ");
		int pin = scanner.nextInt();
		Connection connection = createConnection();
		//fetch balance
		try {
			PreparedStatement fetchBalancePreparedStatement = connection.prepareStatement("SELECT balance FROM account WHERE account_number=? and pin=?");
			fetchBalancePreparedStatement.setString(1, accountNumber);
			fetchBalancePreparedStatement.setInt(2, pin);
			ResultSet resultSet = fetchBalancePreparedStatement.executeQuery();
			if(resultSet.next()) {
				//fetch balance from ResultSet
				double currentBalance = resultSet.getDouble("balance");
				System.out.println("ENTER AMOUNT TO BE WITHDRAW : ");
				double withdrawAmount=scanner.nextDouble();
				if(currentBalance>=withdrawAmount) {
					//do withdraw operation
			PreparedStatement withdrawPreparedStatement = connection.prepareStatement("UPDATE account SET balance=balance-? WHERE account_number=? and pin=?");
					withdrawPreparedStatement.setDouble(1, withdrawAmount);
					withdrawPreparedStatement.setString(2, accountNumber);
					withdrawPreparedStatement.setInt(3, pin);
					withdrawPreparedStatement.executeUpdate();
					System.out.println("WITHDRAW OF AMOUNT "+withdrawAmount+" DONE SUCCESSFULLY");
				}
				else {
					System.out.println("INSUFICIENT BALANCE");
				}
			}else {
				System.out.println("INAVLID ACCOUNT NUMBER OR PIN");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}
	
	 // new add 
	@Override
	public void checkBalance() {

	    System.out.println("ENTER ACCOUNT NUMBER : ");
	    String accountNumber = scanner.next();

	    System.out.println("ENTER PIN : ");
	    int pin = scanner.nextInt();

	    Connection connection = createConnection();

	    try {

	        PreparedStatement ps = connection.prepareStatement(
	                "SELECT balance FROM account WHERE account_number=? AND pin=?");

	        ps.setString(1, accountNumber);
	        ps.setInt(2, pin);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            System.out.println("CURRENT BALANCE : " + rs.getDouble("balance"));
	        } else {
	            System.out.println("INVALID ACCOUNT NUMBER OR PIN");
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        try {
	            connection.close();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	}
     
	// newly add
	@Override
	public void displayAccountDetails() {

	    System.out.println("ENTER ACCOUNT NUMBER : ");
	    String accountNumber = scanner.next();

	    System.out.println("ENTER PIN : ");
	    int pin = scanner.nextInt();

	    Connection connection = createConnection();

	    try {

	        PreparedStatement ps = connection.prepareStatement(
	                "SELECT * FROM account WHERE account_number=? AND pin=?");

	        ps.setString(1, accountNumber);
	        ps.setInt(2, pin);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {

	            System.out.println("--------------------------------");
	            System.out.println("ACCOUNT NUMBER : " + rs.getString("account_number"));
	            System.out.println("NAME           : " + rs.getString("name"));
	            System.out.println("EMAIL          : " + rs.getString("email"));
	            System.out.println("PHONE NUMBER   : " + rs.getLong("phone_number"));
	            System.out.println("BANK NAME      : " + rs.getString("bank_name"));
	            System.out.println("BALANCE        : " + rs.getDouble("balance"));
	            System.out.println("--------------------------------");

	        } else {
	            System.out.println("INVALID ACCOUNT NUMBER OR PIN");
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        try {
	            connection.close();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	}
	@Override
	public void updateAccount() {
		System.out.println("1.NAME\n2.EMAIL\n3.PHONENUMBER\n4.BANKNAME\n5.PIN");
		System.out.println("COOSE AN OPTION : ");
		int option=scanner.nextInt();
		
			switch(option) {
			case 1://update name
				break;
			case 2:
				break;
			case 3:
				break;
			case 4:
				break;
			case 5:
				break;
			default:
				try {
					throw new InvalidChoiceException("ENTER VALID OPTION..");
				}catch(InvalidChoiceException e) {
					e.printStackTrace();
				}
			}
		
	}
	
	// newly add
	
	@Override
	public void transferAmount() {

	    System.out.println("FROM ACCOUNT NUMBER : ");
	    String fromAcc = scanner.next();

	    System.out.println("ENTER PIN : ");
	    int pin = scanner.nextInt();

	    System.out.println("TO ACCOUNT NUMBER : ");
	    String toAcc = scanner.next();

	    System.out.println("ENTER AMOUNT : ");
	    double amount = scanner.nextDouble();

	    Connection connection = createConnection();

	    try {

	        connection.setAutoCommit(false);

	        PreparedStatement ps1 = connection.prepareStatement(
	                "SELECT balance FROM account WHERE account_number=? AND pin=?");

	        ps1.setString(1, fromAcc);
	        ps1.setInt(2, pin);

	        ResultSet rs = ps1.executeQuery();

	        if (rs.next()) {

	            double balance = rs.getDouble("balance");

	            if (balance >= amount) {

	                PreparedStatement withdraw = connection.prepareStatement(
	                        "UPDATE account SET balance=balance-? WHERE account_number=?");

	                withdraw.setDouble(1, amount);
	                withdraw.setString(2, fromAcc);

	                PreparedStatement deposit = connection.prepareStatement(
	                        "UPDATE account SET balance=balance+? WHERE account_number=?");

	                deposit.setDouble(1, amount);
	                deposit.setString(2, toAcc);

	                int row1 = withdraw.executeUpdate();
	                int row2 = deposit.executeUpdate();

	                if (row1 > 0 && row2 > 0) {
	                    connection.commit();
	                    System.out.println("AMOUNT TRANSFERRED SUCCESSFULLY");
	                } else {
	                    connection.rollback();
	                    System.out.println("TRANSFER FAILED");
	                }

	            } else {
	                System.out.println("INSUFFICIENT BALANCE");
	            }

	        } else {
	            System.out.println("INVALID ACCOUNT NUMBER OR PIN");
	        }

	    } catch (SQLException e) {

	        try {
	            connection.rollback();
	        } catch (SQLException ex) {
	            ex.printStackTrace();
	        }

	        e.printStackTrace();

	    } finally {

	        try {
	            connection.setAutoCommit(true);
	            connection.close();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }

	    }
	}
}
