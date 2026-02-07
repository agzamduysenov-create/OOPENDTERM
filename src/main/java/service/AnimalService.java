package service;

import domain.entities.Animal;
import domain.exceptions.AnimalNotFoundException;
import dto.AnimalDTO;
import factory.DTOBuilder;
import repository.AnimalDAO;
import repository.Repository;

import java.util.List;
import java.util.stream.Collectors;

public class AnimalService {

    private final Repository<Animal, Integer> animalRepository;

    public AnimalService(Repository<Animal, Integer> animalRepository) {
        this.animalRepository = animalRepository;
    }

    public AnimalService() {
        this.animalRepository = new AnimalDAO();
    }

    public AnimalDTO createAnimal(AnimalDTO dto) {
        validateAnimalDTO(dto);
        Animal animal = DTOBuilder.buildAnimal(dto);
        animalRepository.create(animal);
        return DTOBuilder.buildAnimalDTO(animal);
    }

    public AnimalDTO getAnimalById(int id) {
        Animal animal = animalRepository.findById(id)
                .orElseThrow(() -> new AnimalNotFoundException(id));
        return DTOBuilder.buildAnimalDTO(animal);
    }

    public List<AnimalDTO> getAllAnimals() {
        return animalRepository.findAll()
                .stream()
                .map(DTOBuilder::buildAnimalDTO)
                .collect(Collectors.toList());
    }

    public List<AnimalDTO> getAvailableAnimals() {
        return animalRepository.findAll()
                .stream()
                .filter(animal -> !animal.isAdopted())
                .map(DTOBuilder::buildAnimalDTO)
                .collect(Collectors.toList());
    }

    public AnimalDTO updateAnimal(int id, AnimalDTO dto) {
        if (!animalRepository.exists(id)) {
            throw new AnimalNotFoundException(id);
        }

        Animal existing = animalRepository.findById(id).get();

        if (dto.getName() != null) existing.setName(dto.getName());
        if (dto.getAge() != null) existing.setAge(dto.getAge());
        if (dto.getAdopted() != null) existing.setAdopted(dto.getAdopted());

        animalRepository.update(id, existing);
        return DTOBuilder.buildAnimalDTO(existing);
    }

    public void deleteAnimal(int id) {
        if (!animalRepository.exists(id)) {
            throw new AnimalNotFoundException(id);
        }
        animalRepository.delete(id);
    }

    public AnimalDTO adoptAnimal(int id) {
        Animal animal = animalRepository.findById(id)
                .orElseThrow(() -> new AnimalNotFoundException(id));

        animal.setAdopted(true);
        animalRepository.update(id, animal);
        return DTOBuilder.buildAnimalDTO(animal);
    }

    private void validateAnimalDTO(AnimalDTO dto) {
        if (dto.getName() == null || dto.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Animal name is required");
        }
        if (dto.getAge() == null || dto.getAge() < 0) {
            throw new IllegalArgumentException("Valid age is required");
        }
        if (dto.getType() == null || dto.getType().trim().isEmpty()) {
            throw new IllegalArgumentException("Animal type is required");
        }
    }
}