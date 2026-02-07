package repository;

import config.DatabaseConfig;
import domain.entities.*;
import domain.exceptions.AnimalNotFoundException;
import factory.AnimalFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AnimalDAO implements Repository<Animal, Integer> {

    private final DatabaseConfig dbConfig;

    public AnimalDAO() {
        this.dbConfig = DatabaseConfig.getInstance();
    }

    @Override
    public void create(Animal animal) {
        String sql = "INSERT INTO animals (name, age, animal_type, breed_or_color, adopted) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, animal.getName());
            pstmt.setInt(2, animal.getAge());

            if (animal instanceof Dog) {
                pstmt.setString(3, "Dog");
                pstmt.setString(4, ((Dog) animal).getBreed());
            } else if (animal instanceof Cat) {
                pstmt.setString(3, "Cat");
                pstmt.setString(4, ((Cat) animal).getColor());
            }

            pstmt.setBoolean(5, animal.isAdopted());
            pstmt.executeUpdate();

            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                animal.setId(rs.getInt(1));
            }

            System.out.println("✓ CREATE: Animal added - " + animal.getName());

        } catch (SQLException e) {
            System.err.println("Error creating animal: " + e.getMessage());
            throw new RuntimeException("Failed to create animal", e);
        }
    }

    @Override
    public Optional<Animal> findById(Integer id) {
        String sql = "SELECT * FROM animals WHERE id = ?";

        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return Optional.of(mapResultSet(rs));
            }

        } catch (SQLException e) {
            System.err.println("Error finding animal: " + e.getMessage());
        }

        return Optional.empty();
    }

    @Override
    public List<Animal> findAll() {
        List<Animal> animals = new ArrayList<>();
        String sql = "SELECT * FROM animals";

        try (Connection conn = dbConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                animals.add(mapResultSet(rs));
            }

            System.out.println("✓ READ: Retrieved " + animals.size() + " animals");

        } catch (SQLException e) {
            System.err.println("Error reading animals: " + e.getMessage());
        }

        return animals;
    }

    @Override
    public void update(Integer id, Animal animal) {
        String sql = "UPDATE animals SET name = ?, age = ?, adopted = ?, breed_or_color = ? WHERE id = ?";

        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, animal.getName());
            pstmt.setInt(2, animal.getAge());
            pstmt.setBoolean(3, animal.isAdopted());

            if (animal instanceof Dog) {
                pstmt.setString(4, ((Dog) animal).getBreed());
            } else if (animal instanceof Cat) {
                pstmt.setString(4, ((Cat) animal).getColor());
            }

            pstmt.setInt(5, id);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✓ UPDATE: Animal updated - " + animal.getName());
            } else {
                throw new AnimalNotFoundException(id);
            }

        } catch (SQLException e) {
            System.err.println("Error updating animal: " + e.getMessage());
            throw new RuntimeException("Failed to update animal", e);
        }
    }

    @Override
    public void delete(Integer id) {
        String sql = "DELETE FROM animals WHERE id = ?";

        try (Connection conn = dbConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("✓ DELETE: Animal removed with ID - " + id);
            } else {
                throw new AnimalNotFoundException(id);
            }

        } catch (SQLException e) {
            System.err.println("Error deleting animal: " + e.getMessage());
            throw new RuntimeException("Failed to delete animal", e);
        }
    }

    public List<Animal> findAvailable() {
        List<Animal> animals = new ArrayList<>();
        String sql = "SELECT * FROM animals WHERE adopted = FALSE";

        try (Connection conn = dbConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                animals.add(mapResultSet(rs));
            }

        } catch (SQLException e) {
            System.err.println("Error reading available animals: " + e.getMessage());
        }

        return animals;
    }

    private Animal mapResultSet(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String name = rs.getString("name");
        int age = rs.getInt("age");
        String type = rs.getString("animal_type");
        String breedOrColor = rs.getString("breed_or_color");
        boolean adopted = rs.getBoolean("adopted");

        Animal animal = AnimalFactory.createAnimal(type, name, age, breedOrColor);
        animal.setId(id);
        animal.setAdopted(adopted);

        return animal;
    }
}