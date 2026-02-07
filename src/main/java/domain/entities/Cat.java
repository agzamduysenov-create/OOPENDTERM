package domain.entities;

public class Cat extends Animal {
    private String color;

    public Cat(String name, int age, String color) {
        super(name, age);
        this.color = color;
    }

    public Cat(int id, String name, int age, String color, boolean adopted) {
        super(id, name, age, adopted);
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public void Info() {
        System.out.println("🐈 Cat: " + getName() + ", Age: " + getAge() + ", Color: " + color + ", Adopted: " + isAdopted());
    }

    @Override
    public String toString() {
        return "Cat{id=" + getId() + ", name='" + getName() + "', age=" + getAge() + ", color='" + color + "', adopted=" + isAdopted() + "}";
    }
}