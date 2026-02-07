package controller;

import com.google.gson.Gson;
import dto.AnimalDTO;
import service.AnimalService;
import spark.Route;

import java.util.HashMap;
import java.util.Map;

public class AnimalController {

    private final AnimalService animalService;
    private final Gson gson;

    public AnimalController() {
        this.animalService = new AnimalService();
        this.gson = new Gson();
    }

    public AnimalController(AnimalService animalService) {
        if (animalService == null) {
            throw new IllegalArgumentException("AnimalService cannot be null");
        }
        this.animalService = animalService;
        this.gson = new Gson();
    }

    public Route getAllAnimals() {
        return (req, res) -> {
            res.type("application/json");
            return gson.toJson(animalService.getAllAnimals());
        };
    }

    public Route getAvailableAnimals() {
        return (req, res) -> {
            res.type("application/json");
            return gson.toJson(animalService.getAvailableAnimals());
        };
    }

    public Route getAnimalById() {
        return (req, res) -> {
            res.type("application/json");
            try {
                int id = Integer.parseInt(req.params(":id"));
                AnimalDTO animal = animalService.getAnimalById(id);
                return gson.toJson(animal);
            } catch (NumberFormatException e) {
                res.status(400);
                return createErrorResponse("Invalid ID format");
            } catch (Exception e) {
                res.status(404);
                return createErrorResponse(e.getMessage());
            }
        };
    }

    public Route createAnimal() {
        return (req, res) -> {
            res.type("application/json");
            try {
                AnimalDTO dto = gson.fromJson(req.body(), AnimalDTO.class);
                AnimalDTO created = animalService.createAnimal(dto);
                res.status(201);
                return gson.toJson(created);
            } catch (IllegalArgumentException e) {
                res.status(400);
                return createErrorResponse(e.getMessage());
            } catch (Exception e) {
                res.status(500);
                return createErrorResponse("Failed to create animal: " + e.getMessage());
            }
        };
    }

    public Route updateAnimal() {
        return (req, res) -> {
            res.type("application/json");
            try {
                int id = Integer.parseInt(req.params(":id"));
                AnimalDTO dto = gson.fromJson(req.body(), AnimalDTO.class);
                AnimalDTO updated = animalService.updateAnimal(id, dto);
                return gson.toJson(updated);
            } catch (NumberFormatException e) {
                res.status(400);
                return createErrorResponse("Invalid ID format");
            } catch (Exception e) {
                res.status(404);
                return createErrorResponse(e.getMessage());
            }
        };
    }

    public Route deleteAnimal() {
        return (req, res) -> {
            res.type("application/json");
            try {
                int id = Integer.parseInt(req.params(":id"));
                animalService.deleteAnimal(id);
                res.status(204);
                return "";
            } catch (NumberFormatException e) {
                res.status(400);
                return createErrorResponse("Invalid ID format");
            } catch (Exception e) {
                res.status(404);
                return createErrorResponse(e.getMessage());
            }
        };
    }

    public Route adoptAnimal() {
        return (req, res) -> {
            res.type("application/json");
            try {
                int id = Integer.parseInt(req.params(":id"));
                AnimalDTO adopted = animalService.adoptAnimal(id);
                return gson.toJson(adopted);
            } catch (Exception e) {
                res.status(404);
                return createErrorResponse(e.getMessage());
            }
        };
    }

    private String createErrorResponse(String message) {
        Map<String, String> error = new HashMap<>();
        error.put("error", message);
        return gson.toJson(error);
    }
}