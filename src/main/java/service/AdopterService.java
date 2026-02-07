package service;

import domain.entities.Adopter;
import dto.AdopterDTO;
import factory.DTOBuilder;
import repository.AdopterDAO;
import repository.Repository;

import java.util.List;
import java.util.stream.Collectors;

public class AdopterService {

    private final Repository<Adopter, Integer> adopterRepository;

    public AdopterService(Repository<Adopter, Integer> adopterRepository) {
        this.adopterRepository = adopterRepository;
    }

    public AdopterService() {
        this.adopterRepository = new AdopterDAO();
    }

    public AdopterDTO createAdopter(AdopterDTO dto) {
        validateAdopterDTO(dto);
        Adopter adopter = DTOBuilder.buildAdopter(dto);
        adopterRepository.create(adopter);
        return DTOBuilder.buildAdopterDTO(adopter);
    }

    public AdopterDTO getAdopterById(int id) {
        Adopter adopter = adopterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Adopter not found: " + id));
        return DTOBuilder.buildAdopterDTO(adopter);
    }

    public List<AdopterDTO> getAllAdopters() {
        return adopterRepository.findAll()
                .stream()
                .map(DTOBuilder::buildAdopterDTO)
                .collect(Collectors.toList());
    }

    public AdopterDTO updateAdopter(int id, AdopterDTO dto) {
        Adopter existing = adopterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Adopter not found: " + id));

        if (dto.getName() != null) existing.setName(dto.getName());
        if (dto.getAge() != null) existing.setAge(dto.getAge());
        if (dto.getAdoptedPets() != null) existing.setAdoptedPets(dto.getAdoptedPets());

        adopterRepository.update(id, existing);
        return DTOBuilder.buildAdopterDTO(existing);
    }

    public void deleteAdopter(int id) {
        if (!adopterRepository.exists(id)) {
            throw new RuntimeException("Adopter not found: " + id);
        }
        adopterRepository.delete(id);
    }

    private void validateAdopterDTO(AdopterDTO dto) {
        if (dto.getName() == null || dto.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Adopter name is required");
        }
        if (dto.getAge() == null || dto.getAge() < 18) {
            throw new IllegalArgumentException("Adopter must be 18 or older");
        }
    }
}