package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.Pet;

public class PetDAO {

    private String url = "jdbc:mysql://localhost:3306/animal_adoption";
    private String username = "root";
    private String password = "sesame";

    public ArrayList<Pet> getAllPets() {

        ArrayList<Pet> pets = new ArrayList<>();

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(
                    url, username, password);

            System.out.println("Connected to database!");

            String sql = "SELECT * FROM pets";

            System.out.println("Running query...");

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("Found pet: " + rs.getString("breed"));

                Pet pet = new Pet(
                        rs.getString("breed"),
                        rs.getString("color"),
                        rs.getString("size"),
                        rs.getDouble("adoption_price")
                );

                pets.add(pet);
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return pets;
    }
}
