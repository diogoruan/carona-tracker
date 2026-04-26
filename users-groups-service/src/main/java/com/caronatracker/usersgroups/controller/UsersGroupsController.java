package com.caronatracker.usersgroups.controller;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class UsersGroupsController {

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "ok", "service", "users-groups-service");
    }

    @GetMapping("/api/users/{id}")
    public Map<String, String> getUser(@PathVariable String id) {
        return Map.of(
                "id", "placeholder",
                "name", "User Placeholder",
                "message", "Users service - to be implemented by Felipe"
        );
    }

    @GetMapping("/api/groups/{id}")
    public Map<String, Object> getGroup(@PathVariable String id) {
        return Map.of(
                "id", "placeholder",
                "name", "Group Placeholder",
                "distanceKm", 45.0,
                "fuelConsumptionKmL", 12.0,
                "fuelPricePerLiter", 5.89
        );
    }
}
