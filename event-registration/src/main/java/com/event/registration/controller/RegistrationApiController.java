package com.event.registration.controller;

import com.event.registration.model.Registration;
import com.event.registration.service.RegistrationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class RegistrationApiController {

    private final RegistrationService registrationService;

    public RegistrationApiController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @PostMapping("/register")
    public Registration register(@RequestBody Registration registration) {
        return registrationService.save(registration);
    }

    @GetMapping("/registrations")
    public List<Registration> getRegistrations() {
        return registrationService.getAll();
    }
}
