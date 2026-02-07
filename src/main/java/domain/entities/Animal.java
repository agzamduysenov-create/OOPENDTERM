package domain.entities;

import domain.exceptions.InvalidAgeException;

public class Animal {
    private int id;
    private String name;
    private int age;
    private boolean adopted;

    public Animal(String name, int age) {
        if (age < 0) {
            throw new InvalidAgeException(age);
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Animal name cannot be empty");
        }
        this.name = name;
        this.age = age;
        this.adopted = false;
    }

    public Animal(int id, String name, int age, boolean adopted) {
        this(name, age);
        this.id = id;
        this.adopted = adopted;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Animal name cannot be empty");
        }
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0) {
            throw new InvalidAgeException(age);
        }
        this.age = age;
    }

    public boolean isAdopted() {
        return adopted;
    }

    public void setAdopted(boolean adopted) {
        this.adopted = adopted;
    }

    public void checkAdoptionStatus() {
        if (adopted) {
            System.out.println("🏠 " + name + " has been adopted");
        } else {
            System.out.println("🏥 " + name + " is available for adoption");
        }
    }

    public void Info() {
        System.out.println("Animal: " + name + ", Age: " + age + ", Adopted: " + adopted);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Animal animal = (Animal) obj;
        return age == animal.age && name.equals(animal.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode() + age;
    }

    @Override
    public String toString() {
        return "Animal{id=" + id + ", name='" + name + "', age=" + age + ", adopted=" + adopted + "}";
    }
}