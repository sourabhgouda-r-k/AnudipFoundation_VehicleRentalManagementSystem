package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.User;
import util.DBConnection;

public class UserDAO {

    public boolean registerUser(User user) {

        String query = "INSERT INTO users(full_name, email, phone, password, address) VALUES (?, ?, ?, ?, ?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, user.getFullName());
            pst.setString(2, user.getEmail());
            pst.setString(3, user.getPhone());
            pst.setString(4, user.getPassword());
            pst.setString(5, user.getAddress());

            int rows = pst.executeUpdate();

            if (rows > 0) {

                return true;

            } else {

                return false;
            }

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }
    public User loginUser(String email, String password) {

    String query =
            "SELECT * FROM users WHERE email = ? AND password = ?";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement pst = con.prepareStatement(query);

        pst.setString(1, email);
        pst.setString(2, password);

        ResultSet rs = pst.executeQuery();

        if (rs.next()) {

            User user = new User();

            user.setUserId(rs.getInt("user_id"));
            user.setFullName(rs.getString("full_name"));
            user.setEmail(rs.getString("email"));
            user.setPhone(rs.getString("phone"));
            user.setAddress(rs.getString("address"));

            return user;

        } else {

            return null;
        }

    } catch (Exception e) {

        e.printStackTrace();

        return null;
    }
}
}