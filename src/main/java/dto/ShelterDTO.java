package dto;

public class ShelterDTO {
    private Integer id;
    private String name;
    private String location;
    private Integer capacity;
    private Integer currentAnimals;

    public ShelterDTO() {}

    public ShelterDTO(Integer id, String name, String location, Integer capacity, Integer currentAnimals) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.capacity = capacity;
        this.currentAnimals = currentAnimals;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
    public Integer getCurrentAnimals() { return currentAnimals; }
    public void setCurrentAnimals(Integer currentAnimals) { this.currentAnimals = currentAnimals; }
}