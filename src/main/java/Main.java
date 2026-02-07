import config.DatabaseConfig;
import controller.*;
import spark.Spark;

public class Main {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  🐾 PET ADOPTION PLATFORM REST API  🐾");
        System.out.println("========================================\n");

        System.out.println("1. Testing Database Connection:");
        DatabaseConfig.getInstance().testConnection();
        System.out.println();

        AnimalController animalController = new AnimalController();
        AdopterController adopterController = new AdopterController();
        ShelterController shelterController = new ShelterController();

        Spark.port(4567);

        Spark.before((request, response) -> {
            response.header("Access-Control-Allow-Origin", "*");
            response.header("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
            response.header("Access-Control-Allow-Headers", "Content-Type");
        });

        System.out.println("2. Configuring REST API Endpoints:");

        // Animals
        Spark.get("/api/animals", animalController.getAllAnimals());
        Spark.get("/api/animals/available", animalController.getAvailableAnimals());
        Spark.get("/api/animals/:id", animalController.getAnimalById());
        Spark.post("/api/animals", animalController.createAnimal());
        Spark.put("/api/animals/:id", animalController.updateAnimal());
        Spark.put("/api/animals/:id/adopt", animalController.adoptAnimal());
        Spark.delete("/api/animals/:id", animalController.deleteAnimal());

        System.out.println("✓ Animal endpoints registered");

        // Adopters
        Spark.get("/api/adopters", adopterController.getAllAdopters());
        Spark.get("/api/adopters/:id", adopterController.getAdopterById());
        Spark.post("/api/adopters", adopterController.createAdopter());
        Spark.put("/api/adopters/:id", adopterController.updateAdopter());
        Spark.delete("/api/adopters/:id", adopterController.deleteAdopter());

        System.out.println("✓ Adopter endpoints registered");

        // Shelters
        Spark.get("/api/shelters", shelterController.getAllShelters());
        Spark.get("/api/shelters/:id", shelterController.getShelterById());
        Spark.post("/api/shelters", shelterController.createShelter());
        Spark.put("/api/shelters/:id", shelterController.updateShelter());
        Spark.delete("/api/shelters/:id", shelterController.deleteShelter());

        System.out.println("✓ Shelter endpoints registered");
        System.out.println();

        Spark.get("/", (req, res) -> {
            res.type("application/json");
            return "{\"message\":\"Pet Adoption Platform REST API\",\"version\":\"1.0\"}";
        });

        Spark.awaitInitialization();

        System.out.println("========================================");
        System.out.println("  ✅ SERVER RUNNING");
        System.out.println("  URL: http://localhost:4567");
        System.out.println("========================================");
    }
}