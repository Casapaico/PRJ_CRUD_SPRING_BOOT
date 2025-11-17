package com.tecsup.demo.controllers;


import com.tecsup.demo.services.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@SessionAttributes("curso")
public class CursoController{
    @Autowired
    private CursoService cursoService;

    @GetMapping("/listar")
    public String listarCurso(Model model){
        model.addAttribute("cursos", cursoService.listar());
        return "listar";
    }
}