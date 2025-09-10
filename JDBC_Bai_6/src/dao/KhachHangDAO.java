/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import database.JDBCUtil;
import java.sql.Statement;
import java.util.ArrayList;
import model.KhachHang;

/**
 *
 * @author hanly
 */
public class KhachHangDAO implements DAOInterface<KhachHang> {

    public static KhachHangDAO getInstance() {
        return new KhachHangDAO();
    }

    @Override
    public int insert(KhachHang t) {
        int ketQua = 0;
        try {
            // Step 1: ket noi
            Connection con = JDBCUtil.getConnection();
            // Step 2: tao statement
            Statement st = con.createStatement();
            // Step 3: thuc thi cau lenh SQL
            String sql = "insert into khacHang(id, hoVaTen, ngaySinh, diaChi) VALUES("
                    + t.getId() + ", '"
                    + t.getHoVaTen() + "','"
                    + t.getNgaySinh() + "','"
                    + t.getDiaChi() + "')";

            ketQua = st.executeUpdate(sql);
            System.out.println("Ban thuc thi cau lenh: " + sql);
            System.out.println("Co: " + ketQua + " dong thay doi");
            JDBCUtil.closeConnection(con);
        } catch (Exception e) {
        }
        return ketQua;
    }

    @Override
    public int update(KhachHang t) {
        int ketQua = 0;
        try {
            Connection con = JDBCUtil.getConnection();
            Statement st = con.createStatement();
            String sql = "UPDATE khacHang SET "
                    + " hoVaTen='" + t.getHoVaTen() + "',"
                    + " ngaySinh='" + t.getNgaySinh() + "',"
                    + " diaChi='" + t.getDiaChi() + "'"
                    + " WHERE id=" + t.getId();
            ketQua = st.executeUpdate(sql);
            System.out.println("Thuc hien cau lenh: " + sql);
            System.out.println("Co: " + ketQua + " dong thay doi");
            JDBCUtil.closeConnection(con);
        } catch (Exception e) {
        }
        return ketQua;
    }

    @Override
    public int delete(KhachHang t) {
        int ketQua = 0;
        try {
            Connection con = JDBCUtil.getConnection();
            Statement st = con.createStatement();
            String sql = "DELETE from khacHang"
                    + " WHERE id=" + t.getId();
            ketQua = st.executeUpdate(sql);
            System.out.println("Thuc hien cau lenh: " + sql);
            System.out.println("Co: " + ketQua + " dong thay doi");
            JDBCUtil.closeConnection(con);
        } catch (Exception e) {
        }
        return ketQua;
    }

    @Override
    public ArrayList<KhachHang> selectAll() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public KhachHang selectById(KhachHang t) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public ArrayList<KhachHang> selectByCondition(String condition) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
