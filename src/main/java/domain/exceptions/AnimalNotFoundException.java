package domain.exceptions;

public class AnimalNotFoundException extends RuntimeException {

    private final int animalId;

    public AnimalNotFoundException(int id) {
        super("Animal not found with ID: " + id);
        this.animalId = id;
    }

    public AnimalNotFoundException(String message, int id) {
        super(message);
        this.animalId = id;
    }

    public int getAnimalId() {
        return animalId;
    }

    @Override
    public String toString() {
        return "AnimalNotFoundException: " + getMessage() + " (ID: " + animalId + ")";
    }
}