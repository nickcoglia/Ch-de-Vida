package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping({"/", "/home"})
    public String index(Model model) {
        model.addAttribute("title", "Chá de Vida");
        return "index"; // isso irá carregar templates/index.html
    }
    
    @GetMapping("/contato")
    public String contato(Model model) {
        model.addAttribute("title", "Chá de Vida - Contato");
        return "contato"; // vai carregar templates/contato.html
    }
    
    @GetMapping("/doacao")
    public String doacao(Model model) {
        model.addAttribute("title", "Chá de Vida - Doação");
        return "doacao"; // carrega templates/doacao.html
    }
    @GetMapping("/galeria")
    public String galeria(Model model) {
        model.addAttribute("title", "Chá de Vida - Galeria");
        return "galeria"; // carrega templates/galeria.html
    }

}
