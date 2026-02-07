package domain.entities;

import domain.exceptions.InvalidAgeException;

public class Adopter extends Person {
    private int id;
    private int adoptedPets;

    public Adopter(String name, int age, int adoptedPets) {
        super(name, age);
        if (age < 18) {
            throw new  InvalidAgeException("Adopter must be 18 or older. Provided age: " + age, age);
        }
        this.adoptedPets = adoptedPets;
    }

    public Adopter(int id, String name, int age, int adoptedPets) {
        this(name, age, adoptedPets);
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAdoptedPets() {
        return adoptedPets;
    }

    public void setAdoptedPets(int adoptedPets) {
        if (adoptedPets < 0) {
            throw new IllegalArgumentException("Adopted pets count cannot be negative");
        }
        this.adoptedPets = adoptedPets;
    }

    public void adoptAnimal(Animal animal) {
        if (animal.isAdopted()) {
            System.out.println("❌ " + animal.getName() + " is already adopted!");
        } else {
            animal.setAdopted(true);
            this.adoptedPets++;
            System.out.println("✓ " + getName() + " adopted " + animal.getName());
        }
    }

    @Override
    public void Info() {
        System.out.println("Adopter: " + getName() + ", Age: " + getAge() + ", Adopted pets: " + adoptedPets);
    }

    @Override
    public String toString() {
        return "Adopter{id=" + id + ", name='" + getName() + "', age=" + getAge() + ", adoptedPets=" + adoptedPets + "}";
    }
}