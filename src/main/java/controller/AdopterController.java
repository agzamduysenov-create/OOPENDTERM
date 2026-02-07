package controller;

import com.google.gson.Gson;
import dto.AdopterDTO;
import service.AdopterService;
import spark.Route;

import java.util.HashMap;
import java.util.Map;

public class AdopterController {

    private final AdopterService adopterService;
    private final Gson gson;

    public AdopterController() {
        this.adopterService = new AdopterService();
        this.gson = new Gson();
    }

    public AdopterController(AdopterService adopterService) {
        if (adopterService == null) {
            throw new IllegalArgumentException("AdopterService cannot be null");
        }
        this.adopterService = adopterService;
        this.gson = new Gson();
    }

    public Route getAllAdopters() {
        return (req, res) -> {
            res.type("application/json");
            return gson.toJson(adopterService.getAllAdopters());
        };
    }

    public Route getAdopterById() {
        return (req, res) -> {
            res.type("application/json");
            try {
                int id = Integer.parseInt(req.params(":id"));
                return gson.toJson(adopterService.getAdopterById(id));
            } catch (NumberFormatException e) {
                res.status(400);
                return createErrorResponse("Invalid ID format");
            } catch (Exception e) {
                res.status(404);
                return createErrorResponse(e.getMessage());
            }
        };
    }

    public Route createAdopter() {
        return (req, res) -> {
            res.type("application/json");
            try {
                AdopterDTO dto = gson.fromJson(req.body(), AdopterDTO.class);
                AdopterDTO created = adopterService.createAdopter(dto);
                res.status(201);
                return gson.toJson(created);
            } catch (IllegalArgumentException e) {
                res.status(400);
                return createErrorResponse(e.getMessage());
            } catch (Exception e) {
                res.status(500);
                return createErrorResponse("Failed to create adopter: " + e.getMessage());
            }
        };
    }

    public Route updateAdopter() {
        return (req, res) -> {
            res.type("application/json");
            try {
                int id = Integer.parseInt(req.params(":id"));
                AdopterDTO dto = gson.fromJson(req.body(), AdopterDTO.class);
                return gson.toJson(adopterService.updateAdopter(id, dto));
            } catch (NumberFormatException e) {
                res.status(400);
                return createErrorResponse("Invalid ID format");
            } catch (Exception e) {
                res.status(404);
                return createErrorResponse(e.getMessage());
            }
        };
    }

    public Route deleteAdopter() {
        return (req, res) -> {
            res.type("application/json");
            try {
                int id = Integer.parseInt(req.params(":id"));
                adopterService.deleteAdopter(id);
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