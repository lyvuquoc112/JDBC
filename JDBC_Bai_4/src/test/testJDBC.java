package test;

import java.sql.Connection;
import database.JDBCUtil;
import java.sql.Statement;

public class testJDBC {

    public static void main(String[] args) {
        try {
            // Bước 1: tạo kết nối
            Connection connection = JDBCUtil.getConnection();

            // Bước 2: Tạo ra đối tượng statement
            Statement st = connection.createStatement();
            
            // Bước 3: Thực thi một câu lệnh sql
            String sql = "insert into [dbo].[Persons](last_name, first_name, gender, dob, income)"
                    + "VALUES"
                    + "('Ly', 'Vu', 'Nam', '2005-02-16', 15000.50)";

            int check = st.executeUpdate(sql);
            
            // Bước 4: xử lí kết quả
            System.out.println("So dong thay doi: " + check);
            if(check>0){ 
                System.out.println("Them du lieu thanh cong");
            }else{
                System.out.println("Them du lieu that bai");
            }
            // Bước 5: ngắt kết nối 
            JDBCUtil.closeConnection(connection); 
        } catch (Exception e) {
        }
    }
}
