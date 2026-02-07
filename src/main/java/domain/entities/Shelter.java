package domain.entities;

import java.util.ArrayList;
import java.util.List;

public class Shelter {
    private int id;
    private String name;
    private String location;
    private int capacity;
    private int currentAnimals;
    private List<Animal> animals;
    private List<Adopter> adopters;

    public Shelter(String name, String location, int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.name = name;
        this.location = location;
        this.capacity = capacity;
        this.currentAnimals = 0;
        this.animals = new ArrayList<>();
        this.adopters = new ArrayList<>();
    }

    public Shelter(int id, String name, String location, int capacity, int currentAnimals) {
        this(name, location, capacity);
        this.id = id;
        this.currentAnimals = currentAnimals;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public int getCurrentAnimals() { return currentAnimals; }
    public void setCurrentAnimals(int currentAnimals) { this.currentAnimals = currentAnimals; }

    public void addAnimal(Animal animal) {
        if (animals.size() >= capacity) {
            System.out.println("❌ Shelter is full!");
        } else {
            animals.add(animal);
            currentAnimals++;
        }
    }

    public void showAvailableAnimals() {
        animals.stream().filter(a -> !a.isAdopted()).forEach(Animal::Info);
    }

    @Override
    public String toString() {
        return "Shelter{id=" + id + ", name='" + name + "', location='" + location + "', capacity=" + capacity + "}";
    }
}