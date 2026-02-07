package controller;

import com.google.gson.Gson;
import dto.ShelterDTO;
import service.ShelterService;
import spark.Route;

import java.util.HashMap;
import java.util.Map;

public class ShelterController {

    private final ShelterService shelterService;
    private final Gson gson;

    public ShelterController() {
        this.shelterService = new ShelterService();
        this.gson = new Gson();
    }

    public ShelterController(ShelterService shelterService) {
        if (shelterService == null) {
            throw new IllegalArgumentException("ShelterService cannot be null");
        }
        this.shelterService = shelterService;
        this.gson = new Gson();
    }

    public Route getAllShelters() {
        return (req, res) -> {
            res.type("application/json");
            return gson.toJson(shelterService.getAllShelters());
        };
    }

    public Route getShelterById() {
        return (req, res) -> {
            res.type("application/json");
            try {
                int id = Integer.parseInt(req.params(":id"));
                return gson.toJson(shelterService.getShelterById(id));
            } catch (NumberFormatException e) {
                res.status(400);
                return createErrorResponse("Invalid ID format");
            } catch (Exception e) {
                res.status(404);
                return createErrorResponse(e.getMessage());
            }
        };
    }

    public Route createShelter() {
        return (req, res) -> {
            res.type("application/json");
            try {
                ShelterDTO dto = gson.fromJson(req.body(), ShelterDTO.class);
                ShelterDTO created = shelterService.createShelter(dto);
                res.status(201);
                return gson.toJson(created);
            } catch (IllegalArgumentException e) {
                res.status(400);
                return createErrorResponse(e.getMessage());
            } catch (Exception e) {
                res.status(500);
                return createErrorResponse("Failed to create shelter: " + e.getMessage());
            }
        };
    }

    public Route updateShelter() {
        return (req, res) -> {
            res.type("application/json");
            try {
                int id = Integer.parseInt(req.params(":id"));
                ShelterDTO dto = gson.fromJson(req.body(), ShelterDTO.class);
                return gson.toJson(shelterService.updateShelter(id, dto));
            } catch (NumberFormatException e) {
                res.status(400);
                return createErrorResponse("Invalid ID format");
            } catch (Exception e) {
                res.status(404);
                return createErrorResponse(e.getMessage());
            }
        };
    }

    public Route deleteShelter() {
        return (req, res) -> {
            res.type("application/json");
            try {
                int id = Integer.parseInt(req.params(":id"));
                shelterService.deleteShelter(id);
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

    private String createErrorResponse(String message) {
        Map<String, String> error = new HashMap<>();
        error.put("error", message);
        return gson.toJson(error);
    }
}