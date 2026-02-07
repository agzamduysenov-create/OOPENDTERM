package domain.entities;

public class Dog extends Animal {
    private String breed;

    public Dog(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;
    }

    public Dog(int id, String name, int age, String breed, boolean adopted) {
        super(id, name, age, adopted);
        this.breed = breed;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    @Override
    public void Info() {
        System.out.println("🐕 Dog: " + getName() + ", Age: " + getAge() + ", Breed: " + breed + ", Adopted: " + isAdopted());
    }

    @Override
    public String toString() {
        return "Dog{id=" + getId() + ", name='" + getName() + "', age=" + getAge() + ", breed='" + breed + "', adopted=" + isAdopted() + "}";
    }
}