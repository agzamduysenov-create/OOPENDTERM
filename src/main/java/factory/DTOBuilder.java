package factory;

import domain.entities.*;
import dto.*;

public class DTOBuilder {

    public static AnimalDTO buildAnimalDTO(Animal animal) {
        if (animal == null) return null;

        String type;
        String breedOrColor;

        if (animal instanceof Dog) {
            type = "Dog";
            breedOrColor = ((Dog) animal).getBreed();
        } else if (animal instanceof Cat) {
            type = "Cat";
            breedOrColor = ((Cat) animal).getColor();
        } else {
            type = "Unknown";
            breedOrColor = "";
        }

        return new AnimalDTO(animal.getId(), animal.getName(), animal.getAge(), type, breedOrColor, animal.isAdopted());
    }

    public static Animal buildAnimal(AnimalDTO dto) {
        if (dto == null) return null;

        Animal animal = AnimalFactory.createAnimal(dto.getType(), dto.getName(), dto.getAge(), dto.getBreedOrColor());

        if (dto.getId() != null) {
            animal.setId(dto.getId());
        }
        if (dto.getAdopted() != null) {
            animal.setAdopted(dto.getAdopted());
        }

        return animal;
    }

    public static AdopterDTO buildAdopterDTO(Adopter adopter) {
        if (adopter == null) return null;
        return new AdopterDTO(adopter.getId(), adopter.getName(), adopter.getAge(), adopter.getAdoptedPets());
    }

    public static Adopter buildAdopter(AdopterDTO dto) {
        if (dto == null) return null;

        Adopter adopter = new Adopter(dto.getName(), dto.getAge(), dto.getAdoptedPets());

        if (dto.getId() != null) {
            adopter.setId(dto.getId());
        }

        return adopter;
    }

    public static ShelterDTO buildShelterDTO(Shelter shelter) {
        if (shelter == null) return null;
        return new ShelterDTO(shelter.getId(), shelter.getName(), shelter.getLocation(), shelter.getCapacity(), shelter.getCurrentAnimals());
    }

    public static Shelter buildShelter(ShelterDTO dto) {
        if (dto == null) return null;

        Shelter shelter = new Shelter(dto.getName(), dto.getLocation(), dto.getCapacity());

        if (dto.getId() != null) {
            shelter.setId(dto.getId());
        }
        if (dto.getCurrentAnimals() != null) {
            shelter.setCurrentAnimals(dto.getCurrentAnimals());
        }

        return shelter;
    }
}