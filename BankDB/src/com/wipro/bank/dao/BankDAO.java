package com.wipro.bank.dao;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.wipro.bank.bean.TransferBean;
import com.wipro.bank.util.DBUtil;

public class BankDAO {
	public int generateSequenceNumber() {
		Connection connection=DBUtil.getDBConnection();
		String query="SELECT transaction_seq.NEXTVAL FROM dual";
		try {
			PreparedStatement ps=connection.prepareStatement(query);
			ResultSet rs =ps.executeQuery();
			rs.next();
			int seqNumber=rs.getInt(1);
			return seqNumber;
		}catch(SQLException e) {
			e.printStackTrace();
			return 0;
		}
	}
	
	public boolean validateAccount(String accountNumber) {
		boolean isValid=false;
		
		Connection connection=DBUtil.getDBConnection();
		String q1="SELECT * FROM ACCOUNT_TBL WHERE Account_number = ? ";
		try {
			PreparedStatement stmt=connection.prepareStatement(q1);
			stmt.setString(1, accountNumber);		
			ResultSet rs=stmt.executeQuery();
			if(rs.next()) {
				isValid=true;
			}
			rs.close();
			stmt.close();
			connection.close();
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return isValid;
	}
	
	public float findBalance(String accountNumber) {
		
		float balance=-1;
		Connection connection=DBUtil.getDBConnection();
		String q2="SELECT Balance FROM ACCOUNT_TBL WHERE Account_number= ? ";
		try {
			PreparedStatement stmt2=connection.prepareStatement(q2);
			stmt2.setString(1,accountNumber );
			ResultSet rs=stmt2.executeQuery();
			if(rs.next()) {
				balance =rs.getFloat(1);
			}
			rs.close();
			stmt2.close();
			connection.close();
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return balance;
	}
	
	public boolean transferMoney(TransferBean transferBean) {
		Connection connection=DBUtil.getDBConnection();
		transferBean.setTransactionID(generateSequenceNumber());
		try {
			String insert="INSERT INTO TRANSFER_TBL VALUES(?,?,?,?,?)";
			PreparedStatement ps=connection.prepareStatement(insert);
			ps.setInt(1,transferBean.getTransactionID());
			ps.setString(2,transferBean.getFromAccountNumber());
			ps.setString(3,transferBean.getToAccountNumber());
			Date d=new Date(transferBean.getDateOfTransaction().getTime());
			ps.setDate(4,d);
			ps.setFloat(5, transferBean.getAmount());
			int rows=ps.executeUpdate();
			if(rows>0) {
				return true;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return false;		
	}
	
	public boolean updateBalance(String accountNumber,float newBalance) {
		Connection connection=DBUtil.getDBConnection();
		String update="UPDATE ACCOUNT_TBL SET Balance= ? WHERE Account_Number= ?";
		try {
			PreparedStatement ps1=connection.prepareStatement(update);
			ps1.setFloat(1,newBalance);
			ps1.setString(2,accountNumber);
			int rows=ps1.executeUpdate();
			if(rows>0) {
				return true;
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
}
