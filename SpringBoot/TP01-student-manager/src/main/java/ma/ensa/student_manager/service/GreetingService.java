package ma.ensa.student_manager.service;

import org.springframework.stereotype.Service;

@Service
public class GreetingService {
    public String message(String nom) {
        return "Bonjour " + nom.toUpperCase() + " !";
    }
}
