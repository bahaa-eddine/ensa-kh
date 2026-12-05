package ma.ensa.student_manager.controller;

import ma.ensa.student_manager.service.GreetingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class HelloController {

    private final GreetingService service;

    public HelloController(GreetingService service) {
        this.service = service;
    }

    @GetMapping("/hello")
    public String hello() {
        return "Bonjour Spring Boot";
    }

    @GetMapping("/bonjour")
    public String helloParam(@RequestParam(defaultValue = "inconnu") String nom) {
        return "Bonjour " + nom;
    }

    @GetMapping("/hello/{nom}")
    public String helloPath(@PathVariable String nom) {
        return service.message(nom);
    }


}
