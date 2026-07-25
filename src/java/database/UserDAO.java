package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    private String url = "jdbc:mysql://localhost:3306/animal_adoption";
    private String username = "root";
    private String password = "sesame";

    public boolean checkLogin(String user, String pass) {

        boolean valid = false;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(
                    url, username, password);

            String sql = "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, user);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                valid = true;
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return valid;
    }
}
