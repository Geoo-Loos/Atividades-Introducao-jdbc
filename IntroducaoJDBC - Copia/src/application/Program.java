package src.application;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import src.jdbc.DB;

public class Program {
    public static void main(String[] args) {
        Connection conn = null;
        Statement st=null;//ConsultaSQL
        ResultSet rs=null; //ResultadoDeConsultaSQL

        try {
            conn=DB.getConnection();

            st= conn.createStatement();

            rs= st.executeQuery("select * from department");

            while (rs.next()) {
                System.out.println(rs.getInt("Id")+","+rs.getString("Name"));
            }
        } catch (SQLException e) {
           e.printStackTrace();
        }
        finally{
            DB.closeResultSet(st);
            DB.closeStatement(st);
            DB.closeConnection();
        }

    }
}
