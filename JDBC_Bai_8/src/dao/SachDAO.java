/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import database.JDBCUtil;
import java.sql.Statement;
import java.util.ArrayList;
import model.Sach;
import java.sql.ResultSet;
/**
 *
 * @author hanly
 */
public class SachDAO implements DAOInterface<Sach>{
    
    public static SachDAO getInstance(){
        return new SachDAO();
    }
 
    @Override
    public int insert(Sach t) {
        int ketQua = 0;
        try {
            // Step 1: tao ket noi den CSDL
            Connection con = JDBCUtil.getConnection();

            // Step 2: tao ra doi tuong statement
            Statement st = con.createStatement();

            // Step 3: thuc thi cau lenh SQL
            String sql = "insert into sach(id, tensach, giaBan, namXuatBan) VALUES ('"
                    + t.getId() + "', '"
                    + t.getTenSach() + "', '"
                    + t.getGiaBan() + "', "
                    + t.getNamXuatBan() + ")";
           
            
            ketQua = st.executeUpdate(sql);
            
            // Step 4: xu li ket qua
            System.out.println("Ban da thuc thi cau lenh: "+sql);
            System.out.println("Co: "+ketQua+" dong bi thay doi!");
            
               
            
            // Step 5: ngat ket noi
            JDBCUtil.closeConnection(con);
        } catch (Exception e) {
        }
        return ketQua;
    }

    @Override
    public int update(Sach t) {
        int ketQua = 0;
        try {
            Connection con = JDBCUtil.getConnection();
            Statement st = con.createStatement();
            
            String sql = "UPDATE sach "
                    +" SET "
                    +" tenSach='"+t.getTenSach()+"'"
                    +", giaBan="+t.getGiaBan()
                    +", namXuatBan="+t.getNamXuatBan()
                    +" Where id ='"+t.getId()+"'";
            
            ketQua = st.executeUpdate(sql);
            
            System.out.println("Ban da thuc thi cau lenh: "+sql);
            System.out.println("Co: "+ketQua+" dong bi thay doi");
            
            JDBCUtil.closeConnection(con);
        } catch (Exception e) {
        }
        return ketQua;
    }

    @Override
    public int delete(Sach t) {
        int ketQua = 0;
        try {
            Connection con = JDBCUtil.getConnection();
            Statement st = con.createStatement();
            
            String sql = "DELETE from sach "
                    +" Where id ='"+t.getId()+"'";
            
            ketQua = st.executeUpdate(sql);
            
            System.out.println("Ban da thuc thi cau lenh: "+sql);
            System.out.println("Co: "+ketQua+" dong bi thay doi");
            
            JDBCUtil.closeConnection(con);
        } catch (Exception e) {
        }
        return ketQua;    }

    @Override
    public ArrayList<Sach> selectAll() {
        ArrayList<Sach> ketQua = new ArrayList<Sach>();
        try {
            // Step 1: tao ket noi den CSDL
            Connection con = JDBCUtil.getConnection();

            // Step 2: tao ra doi tuong statement
            Statement st = con.createStatement();

            // Step 3: thuc thi cau lenh SQL
            String sql = "SELECT * FROM sach";
            // truy vấn toàn bộ thông tin của sách lên 
            System.out.println("Ban da thuc thi cau lenh: "+sql);
            ResultSet rs = st.executeQuery(sql);
            // một cái table chứa thông tin
            
            // Step 4: xu li ket qua
            while (rs.next()) { // hoạt động nếu dòng tiếp theo tồn tại
                String id = rs.getString("id");
                String tenSach = rs.getString("tenSach");
                float giaBan = rs.getFloat("giaBan");
                int namXuatBan = rs.getInt("namXuatBan");
                // tạo object để hứng dữ liệu
                Sach sach = new Sach(id, tenSach, giaBan, namXuatBan);
                // tạo một object mới rồi thêm nó vào arraylist
                ketQua.add(sach);
            }

            // Step 5: ngat ket noi
            JDBCUtil.closeConnection(con);
        } catch (Exception e) {
        }
        return ketQua;
    }

    @Override
    public Sach selectById(Sach t) {
         Sach ketQua = null;
        try {
            // Step 1: tao ket noi den CSDL
            Connection con = JDBCUtil.getConnection();

            // Step 2: tao ra doi tuong statement
            Statement st = con.createStatement();

            // Step 3: thuc thi cau lenh SQL
            String sql = "SELECT * FROM sach WHERE id='"+t.getId()+"'";
            // truy vấn toàn bộ thông tin của sách lên 
            System.out.println("Ban da thuc thi cau lenh: "+sql);
            ResultSet rs = st.executeQuery(sql);
            // một cái table chứa thông tin
            
            // Step 4: xu li ket qua
            while (rs.next()) { // hoạt động nếu dòng tiếp theo tồn tại
                String id = rs.getString("id");
                String tenSach = rs.getString("tenSach");
                float giaBan = rs.getFloat("giaBan");
                int namXuatBan = rs.getInt("namXuatBan");
                // tạo object để hứng dữ liệu
                ketQua = new Sach(id, tenSach, giaBan, namXuatBan);   
            }

            // Step 5: ngat ket noi
            JDBCUtil.closeConnection(con);
        } catch (Exception e) {
        }
        return ketQua;
    }

    @Override
    public ArrayList<Sach> selectByCondition(String condition) {
        ArrayList<Sach> ketQua = new ArrayList<Sach>();
        try {
            // Step 1: tao ket noi den CSDL
            Connection con = JDBCUtil.getConnection();

            // Step 2: tao ra doi tuong statement
            Statement st = con.createStatement();

            // Step 3: thuc thi cau lenh SQL
            String sql = "SELECT * FROM sach WHERE "+condition;
            // truy vấn toàn bộ thông tin của sách lên 
            System.out.println("Ban da thuc thi cau lenh: " + sql);
            ResultSet rs = st.executeQuery(sql);
            // một cái table chứa thông tin

            // Step 4: xu li ket qua
            while (rs.next()) { // hoạt động nếu dòng tiếp theo tồn tại
                String id = rs.getString("id");
                String tenSach = rs.getString("tenSach");
                float giaBan = rs.getFloat("giaBan");
                int namXuatBan = rs.getInt("namXuatBan");
                // tạo object để hứng dữ liệu
                Sach sach = new Sach(id, tenSach, giaBan, namXuatBan);
                // tạo một object mới rồi thêm nó vào arraylist
                ketQua.add(sach);
            }

            // Step 5: ngat ket noi
            JDBCUtil.closeConnection(con);
        } catch (Exception e) {
        }
        return ketQua;
    }

   
    
}
