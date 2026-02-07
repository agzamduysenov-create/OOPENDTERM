package dto;

public class AdopterDTO {
    private Integer id;
    private String name;
    private Integer age;
    private Integer adoptedPets;

    public AdopterDTO() {}

    public AdopterDTO(Integer id, String name, Integer age, Integer adoptedPets) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.adoptedPets = adoptedPets;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    public Integer getAdoptedPets() { return adoptedPets; }
    public void setAdoptedPets(Integer adoptedPets) { this.adoptedPets = adoptedPets; }
}