package com.event.registration.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/") // root URL
    public String index() {
        return "index"; // Spring will look for templates/index.html
    }

    @GetMapping("/view-registrations")
    public String viewRegistrations() {
        return "view-registrations"; // Spring will look for templates/view-registration.html
    }
}
