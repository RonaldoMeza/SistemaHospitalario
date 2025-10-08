// TestController.java
package com.hospital.modules.pacientes.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TestController {

    @GetMapping("/test")
    public String testPage(Model model) {
        model.addAttribute("pageTitle", "Página de Prueba");
        model.addAttribute("message", "¡Spring Boot y Thymeleaf funcionando correctamente!");
        return "test";
    }
}