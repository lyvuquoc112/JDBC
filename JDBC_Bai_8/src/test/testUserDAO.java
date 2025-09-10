/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

import dao.UserDAO;
import model.User;

/**
 *
 * @author hanly
 */
public class testUserDAO {
    public static void main(String[] args) {
        User u1 = new User("u1", "u123", "UUU");
        UserDAO.getInstance().insert(u1);
    }
}
