package com.event.registration.service;

import com.event.registration.model.Registration;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class RegistrationService {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final File file = new File("registrations.json"); // JSON file at project root
    private List<Registration> registrations;

    public RegistrationService() {
        this.registrations = loadFromFile();
    }

    // Save a new registration
    public Registration save(Registration registration) {
        registrations.add(registration);
        saveToFile();
        return registration;
    }

    // Get all registrations
    public List<Registration> getAll() {
        return registrations;
    }

    // ---------- Helper methods ----------

    private List<Registration> loadFromFile() {
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try {
            return objectMapper.readValue(file, new TypeReference<List<Registration>>() {});
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    private void saveToFile() {
        try {
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(file, registrations);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
