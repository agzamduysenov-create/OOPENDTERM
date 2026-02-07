package factory;

import domain.entities.Animal;
import domain.entities.Dog;
import domain.entities.Cat;

public class AnimalFactory {

    public static Animal createAnimal(String type, String name, int age, String breedOrColor) {
        if (type == null || type.trim().isEmpty()) {
            throw new IllegalArgumentException("Animal type cannot be empty");
        }

        switch (type.toUpperCase()) {
            case "DOG":
                return new Dog(name, age, breedOrColor);
            case "CAT":
                return new Cat(name, age, breedOrColor);
            default:
                throw new IllegalArgumentException("Unknown animal type: " + type);
        }
    }

    public static Animal createAnimal(int id, String type, String name, int age, String breedOrColor, boolean adopted) {
        Animal animal = createAnimal(type, name, age, breedOrColor);
        animal.setId(id);
        animal.setAdopted(adopted);
        return animal;
    }
}


