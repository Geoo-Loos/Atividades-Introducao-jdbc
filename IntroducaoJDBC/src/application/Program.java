package src.application;

import java.sql.Connection;

import src.jdbc.DB;

public class Program {
    public static void main(String[] args) {
        Connection conn= DB.getConnection();
        DB.closeConnection();
    }
}
