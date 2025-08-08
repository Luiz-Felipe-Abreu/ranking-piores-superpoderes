package br.com.fiap.demo.Task;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SuperPoderController {

    private final SuperPoderService service;

    public SuperPoderController(SuperPoderService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("superpoderes", service.getAllTasks());
        return "index";
    }
}