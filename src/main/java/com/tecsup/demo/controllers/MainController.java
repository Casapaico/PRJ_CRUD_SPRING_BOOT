package com.tecsup.demo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class MainController {

    @GetMapping("/")
    public String inicio() {
        System.out.println(">>> Acceso a /");
        return "inicio";
    }

    @GetMapping("/lista")
    public String lista() {
        System.out.println(">>> Acceso a /lista");
        return "listar";
    }

    @GetMapping("/docente")
    public String docente() {
        System.out.println(">>> Acceso a /docente");
        return "docente";
    }

    @GetMapping("/test")
    @ResponseBody
    public String test() {
        return "Test OK - Spring Boot funciona correctamente";
    }
}