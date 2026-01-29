package com.wipro.bank.util;

public class TestDB {
    public static void main(String[] args) {
        if (DBUtil.getDBConnection() != null) {
            System.out.println("Connection test PASSED");
        } else {
            System.out.println("Connection test FAILED");
        }
    }
}
