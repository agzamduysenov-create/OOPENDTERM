package repository;

import config.DatabaseConfig;
import domain.entities.Shelter;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ShelterDAO implements Repository<Shelter, Integer> {

    private final DatabaseConfig dbConfig;

    public ShelterDAO() {
        this.dbConfig = DatabaseConfig.getInstance();
    }

    @Override
    public void create(Shelter shelter) {
        String sql = "INSERT INTO shelters (name, location, capacity, current_animals) VALUES (?, ?, ?, ?)";

        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, shelter.getName());
            pstmt.setString(2, shelter.getLocation());
            pstmt.setInt(3, shelter.getCapacity());
            pstmt.setInt(4, shelter.getCurrentAnimals());
            pstmt.executeUpdate();

            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                shelter.setId(rs.getInt(1));
            }

            System.out.println("✓ CREATE: Shelter added - " + shelter.getName());

        } catch (SQLException e) {
            System.err.println("Error creating shelter: " + e.getMessage());
            throw new RuntimeException("Failed to create shelter", e);
        }
    }

    @Override
    public Optional<Shelter> findById(Integer id) {
        String sql = "SELECT * FROM shelters WHERE id = ?";

        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return Optional.of(mapResultSet(rs));
            }

        } catch (SQLException e) {
            System.err.println("Error finding shelter: " + e.getMessage());
        }

        return Optional.empty();
    }

    @Override
    public List<Shelter> findAll() {
        List<Shelter> shelters = new ArrayList<>();
        String sql = "SELECT * FROM shelters";

        try (Connection conn = dbConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                shelters.add(mapResultSet(rs));
            }

            System.out.println("✓ READ: Retrieved " + shelters.size() + " shelters");

        } catch (SQLException e) {
            System.err.println("Error reading shelters: " + e.getMessage());
        }

        return shelters;
    }

    @Override
    public void update(Integer id, Shelter shelter) {
        String sql = "UPDATE shelters SET name = ?, location = ?, capacity = ?, current_animals = ? WHERE id = ?";

        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, shelter.getName());
            pstmt.setString(2, shelter.getLocation());
            pstmt.setInt(3, shelter.getCapacity());
            pstmt.setInt(4, shelter.getCurrentAnimals());
            pstmt.setInt(5, id);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✓ UPDATE: Shelter updated - " + shelter.getName());
            }

        } catch (SQLException e) {
            System.err.println("Error updating shelter: " + e.getMessage());
            throw new RuntimeException("Failed to update shelter", e);
        }
    }

    @Override
    public void delete(Integer id) {
        String sql = "DELETE FROM shelters WHERE id = ?";

        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("✓ DELETE: Shelter removed with ID - " + id);
            }

        } catch (SQLException e) {
            System.err.println("Error deleting shelter: " + e.getMessage());
            throw new RuntimeException("Failed to delete shelter", e);
        }
    }

    private Shelter mapResultSet(ResultSet rs) throws SQLException {
        return new Shelter(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("location"),
                rs.getInt("capacity"),
                rs.getInt("current_animals")
        );
    }
}