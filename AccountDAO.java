package com.dao;

import com.model.Account;
import com.utility.DBUtility;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AccountDAO {

    public int addAccount(Account account) {
        int val = 0;
        String sql = "INSERT INTO account VALUES (?, ?, ?, ?)";
        try (Connection con = DBUtility.getDBConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

        	ps.setLong(1, account.getAccountNumber());
            ps.setString(2, account.getHolderName());
            ps.setString(3, account.getBankName());
            ps.setDouble(4, account.getBalance());

            val = ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("addAccount Exception: " + e);
        }
        return val;
    }

    public int updateAccount(Account account) {
        int val = 0;
        String sql = "UPDATE account SET holder_name=?, bank_name=?, balance=? WHERE account_number=?";
        try (Connection con = DBUtility.getDBConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, account.getHolderName());
            ps.setString(2, account.getBankName());
            ps.setDouble(3, account.getBalance());
            ps.setLong(4, account.getAccountNumber());

            val = ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("updateAccount Exception: " + e);
        }
        return val;
    }

    public int deleteAccount(long accountNumber) {
        int val = 0;
        String sql = "DELETE FROM account WHERE account_number=?";
        try (Connection con = DBUtility.getDBConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

        	ps.setLong(1, accountNumber);
            val = ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("deleteAccount Exception: " + e);
        }
        return val;
    }

    public Account getAccountByNumber(long accountNumber) {
        Account account = null;
        String sql = "SELECT * FROM account WHERE account_number=?";
        try (Connection con = DBUtility.getDBConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

        	ps.setLong(1, accountNumber);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                account = new Account(
                		rs.getLong("account_number"),
                        rs.getString("holder_name"),
                        rs.getString("bank_name"),
                        rs.getDouble("balance")
                );
            }

        } catch (Exception e) {
            System.out.println("getAccountByNumber Exception: " + e);
        }
        return account;
    }

    public List<Account> getAllAccounts() {
        List<Account> list = new ArrayList<>();
        String sql = "SELECT * FROM account";
        try (Connection con = DBUtility.getDBConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Account account = new Account(
                		rs.getLong("account_number"),
                        rs.getString("holder_name"),
                        rs.getString("bank_name"),
                        rs.getDouble("balance")
                );
                list.add(account);
            }

        } catch (Exception e) {
            System.out.println("getAllAccounts Exception: " + e);
        }
        return list;
    }
}
