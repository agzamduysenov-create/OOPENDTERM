package repository;

import config.DatabaseConfig;
import domain.entities.Adopter;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AdopterDAO implements Repository<Adopter, Integer> {

    private final DatabaseConfig dbConfig;

    public AdopterDAO() {
        this.dbConfig = DatabaseConfig.getInstance();
    }

    @Override
    public void create(Adopter adopter) {
        String sql = "INSERT INTO adopters (name, age, adopted_pets) VALUES (?, ?, ?)";

        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, adopter.getName());
            pstmt.setInt(2, adopter.getAge());
            pstmt.setInt(3, adopter.getAdoptedPets());
            pstmt.executeUpdate();

            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                adopter.setId(rs.getInt(1));
            }

            System.out.println("✓ CREATE: Adopter added - " + adopter.getName());

        } catch (SQLException e) {
            System.err.println("Error creating adopter: " + e.getMessage());
            throw new RuntimeException("Failed to create adopter", e);
        }
    }

    @Override
    public Optional<Adopter> findById(Integer id) {
        String sql = "SELECT * FROM adopters WHERE id = ?";

        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return Optional.of(mapResultSet(rs));
            }

        } catch (SQLException e) {
            System.err.println("Error finding adopter: " + e.getMessage());
        }

        return Optional.empty();
    }

    @Override
    public List<Adopter> findAll() {
        List<Adopter> adopters = new ArrayList<>();
        String sql = "SELECT * FROM adopters";

        try (Connection conn = dbConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                adopters.add(mapResultSet(rs));
            }

            System.out.println("✓ READ: Retrieved " + adopters.size() + " adopters");

        } catch (SQLException e) {
            System.err.println("Error reading adopters: " + e.getMessage());
        }

        return adopters;
    }

    @Override
    public void update(Integer id, Adopter adopter) {
        String sql = "UPDATE adopters SET name = ?, age = ?, adopted_pets = ? WHERE id = ?";

        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, adopter.getName());
            pstmt.setInt(2, adopter.getAge());
            pstmt.setInt(3, adopter.getAdoptedPets());
            pstmt.setInt(4, id);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✓ UPDATE: Adopter updated - " + adopter.getName());
            }

        } catch (SQLException e) {
            System.err.println("Error updating adopter: " + e.getMessage());
            throw new RuntimeException("Failed to update adopter", e);
        }
    }

    @Override
    public void delete(Integer id) {
        String sql = "DELETE FROM adopters WHERE id = ?";

        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("✓ DELETE: Adopter removed with ID - " + id);
            }

        } catch (SQLException e) {
            System.err.println("Error deleting adopter: " + e.getMessage());
            throw new RuntimeException("Failed to delete adopter", e);
        }
    }

    private Adopter mapResultSet(ResultSet rs) throws SQLException {
        return new Adopter(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getInt("age"),
                rs.getInt("adopted_pets")
        );
    }
}