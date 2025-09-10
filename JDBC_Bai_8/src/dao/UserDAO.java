/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import database.JDBCUtil;
import java.sql.Statement;
import java.util.ArrayList;
import model.User;
import java.sql.ResultSet;

/**
 *
 * @author hanly
 */
public class UserDAO implements DAOInterface<User> {

    public static UserDAO getInstance() {
        return new UserDAO();
    }

    @Override
    public int insert(User t) {
        int ketQua = 0;
        try {
            // Step 1: tao ket noi den CSDL
            Connection con = JDBCUtil.getConnection();

            // Step 2: tao ra doi tuong statement
            Statement st = con.createStatement();

            // Step 3: thuc thi cau lenh SQL
            String sql = "insert into user(username, password, hovaten) VALUES ('"
                    + t.getUsername() + "', '"
                    + t.getPassword() + "', N'"
                    + t.getHovaten() + "')";

            ketQua = st.executeUpdate(sql);

            // Step 4: xu li ket qua
            System.out.println("Ban da thuc thi cau lenh: " + sql);
            System.out.println("Co: " + ketQua + " dong bi thay doi!");

            // Step 5: ngat ket noi
            JDBCUtil.closeConnection(con);
        } catch (Exception e) {
        }
        return ketQua;
    }

    @Override
    public int update(User t) {
        int ketQua = 0;
        try {
            Connection con = JDBCUtil.getConnection();
            Statement st = con.createStatement();

            String sql = "UPDATE user "
                    + " SET "
                    + " password='" + t.getPassword() + "'"
                    + ", hovaten='" + t.getHovaten() + "'"
                    + " Where username ='" + t.getUsername() + "'";

            ketQua = st.executeUpdate(sql);

            System.out.println("Ban da thuc thi cau lenh: " + sql);
            System.out.println("Co: " + ketQua + " dong bi thay doi");

            JDBCUtil.closeConnection(con);
        } catch (Exception e) {
        }
        return ketQua;
    }

    @Override
    public int delete(User t) {
        int ketQua = 0;
        try {
            Connection con = JDBCUtil.getConnection();
            Statement st = con.createStatement();

            String sql = "DELETE from user "
                    + " Where username ='" + t.getUsername() + "'";

            ketQua = st.executeUpdate(sql);

            System.out.println("Ban da thuc thi cau lenh: " + sql);
            System.out.println("Co: " + ketQua + " dong bi thay doi");

            JDBCUtil.closeConnection(con);
        } catch (Exception e) {
        }
        return ketQua;
    }

    @Override
    public ArrayList<User> selectAll() {
        ArrayList<User> ketQua = new ArrayList<User>();
        try {
            // Step 1: tao ket noi den CSDL
            Connection con = JDBCUtil.getConnection();

            // Step 2: tao ra doi tuong statement
            Statement st = con.createStatement();

            // Step 3: thuc thi cau lenh SQL
            String sql = "SELECT * FROM user";
            // truy vấn toàn bộ thông tin của sách lên 
            System.out.println("Ban da thuc thi cau lenh: " + sql);
            ResultSet rs = st.executeQuery(sql);
            // một cái table chứa thông tin

            // Step 4: xu li ket qua
            while (rs.next()) { // hoạt động nếu dòng tiếp theo tồn tại
                String username = rs.getString("username");
                String password = rs.getString("password");
                String hovaten = rs.getString("hovaten");
                // tạo object để hứng dữ liệu
                User user = new User(username, password, hovaten);
                // tạo một object mới rồi thêm nó vào arraylist
                ketQua.add(user);
            }

            // Step 5: ngat ket noi
            JDBCUtil.closeConnection(con);
        } catch (Exception e) {
        }
        return ketQua;
    }

    @Override
    public User selectById(User t) {
        User ketQua = null;
        try {
            // Step 1: tao ket noi den CSDL
            Connection con = JDBCUtil.getConnection();

            // Step 2: tao ra doi tuong statement
            Statement st = con.createStatement();

            // Step 3: thuc thi cau lenh SQL
            String sql = "SELECT * FROM user WHERE username='" + t.getUsername() + "'";
            // truy vấn toàn bộ thông tin của sách lên 
            System.out.println("Ban da thuc thi cau lenh: " + sql);
            ResultSet rs = st.executeQuery(sql);
            // một cái table chứa thông tin

            // Step 4: xu li ket qua
            while (rs.next()) { // hoạt động nếu dòng tiếp theo tồn tại
                String username = rs.getString("username");
                String password = rs.getString("password");
                String hovaten = rs.getString("hovaten");

                // tạo object để hứng dữ liệu
                ketQua = new User(username, password, hovaten);
            }

            // Step 5: ngat ket noi
            JDBCUtil.closeConnection(con);
        } catch (Exception e) {
        }
        return ketQua;
    }

    @Override
    public ArrayList<User> selectByCondition(String condition) {
        ArrayList<User> ketQua = new ArrayList<User>();
        try {
            // Step 1: tao ket noi den CSDL
            Connection con = JDBCUtil.getConnection();

            // Step 2: tao ra doi tuong statement
            Statement st = con.createStatement();

            // Step 3: thuc thi cau lenh SQL
            String sql = "SELECT * FROM user WHERE " + condition;
            // truy vấn toàn bộ thông tin của sách lên 
            System.out.println("Ban da thuc thi cau lenh: " + sql);
            ResultSet rs = st.executeQuery(sql);
            // một cái table chứa thông tin

            // Step 4: xu li ket qua
            while (rs.next()) { // hoạt động nếu dòng tiếp theo tồn tại
                String username = rs.getString("username");
                String password = rs.getString("password");
                String hovaten = rs.getString("hovaten");

                // tạo object để hứng dữ liệu
                User user = new User(username, password, hovaten);
                // tạo một object mới rồi thêm nó vào arraylist
                ketQua.add(user);
            }

            // Step 5: ngat ket noi
            JDBCUtil.closeConnection(con);
        } catch (Exception e) {
        }
        return ketQua;
    }

}
