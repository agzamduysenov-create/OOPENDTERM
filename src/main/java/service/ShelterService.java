package service;

import domain.entities.Shelter;
import dto.ShelterDTO;
import factory.DTOBuilder;
import repository.Repository;
import repository.ShelterDAO;

import java.util.List;
import java.util.stream.Collectors;

public class ShelterService {

    private final Repository<Shelter, Integer> shelterRepository;

    public ShelterService(Repository<Shelter, Integer> shelterRepository) {
        this.shelterRepository = shelterRepository;
    }

    public ShelterService() {
        this.shelterRepository = new ShelterDAO();
    }

    public ShelterDTO createShelter(ShelterDTO dto) {
        validateShelterDTO(dto);
        Shelter shelter = DTOBuilder.buildShelter(dto);
        shelterRepository.create(shelter);
        return DTOBuilder.buildShelterDTO(shelter);
    }

    public ShelterDTO getShelterById(int id) {
        Shelter shelter = shelterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Shelter not found: " + id));
        return DTOBuilder.buildShelterDTO(shelter);
    }

    public List<ShelterDTO> getAllShelters() {
        return shelterRepository.findAll()
                .stream()
                .map(DTOBuilder::buildShelterDTO)
                .collect(Collectors.toList());
    }

    public ShelterDTO updateShelter(int id, ShelterDTO dto) {
        Shelter existing = shelterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Shelter not found: " + id));

        if (dto.getName() != null) existing.setName(dto.getName());
        if (dto.getLocation() != null) existing.setLocation(dto.getLocation());
        if (dto.getCapacity() != null) existing.setCapacity(dto.getCapacity());
        if (dto.getCurrentAnimals() != null) existing.setCurrentAnimals(dto.getCurrentAnimals());

        shelterRepository.update(id, existing);
        return DTOBuilder.buildShelterDTO(existing);
    }

    public void deleteShelter(int id) {
        if (!shelterRepository.exists(id)) {
            throw new RuntimeException("Shelter not found: " + id);
        }
        shelterRepository.delete(id);
    }

    private void validateShelterDTO(ShelterDTO dto) {
        if (dto.getName() == null || dto.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Shelter name is required");
        }
        if (dto.getLocation() == null || dto.getLocation().trim().isEmpty()) {
            throw new IllegalArgumentException("Shelter location is required");
        }
        if (dto.getCapacity() == null || dto.getCapacity() <= 0) {
            throw new IllegalArgumentException("Valid capacity is required");
        }
    }
}