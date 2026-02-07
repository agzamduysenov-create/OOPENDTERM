package dto;

public class AnimalDTO {
    private Integer id;
    private String name;
    private Integer age;
    private String type;
    private String breedOrColor;
    private Boolean adopted;

    public AnimalDTO() {}

    public AnimalDTO(Integer id, String name, Integer age, String type, String breedOrColor, Boolean adopted) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.type = type;
        this.breedOrColor = breedOrColor;
        this.adopted = adopted;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getBreedOrColor() { return breedOrColor; }
    public void setBreedOrColor(String breedOrColor) { this.breedOrColor = breedOrColor; }
    public Boolean getAdopted() { return adopted; }
    public void setAdopted(Boolean adopted) { this.adopted = adopted; }
}