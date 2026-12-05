package ma.ensa.student_manager.controller;

import ma.ensa.student_manager.model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final List<Student> students = new ArrayList<>();
    private long nextId = 1;

    @GetMapping
    public List<Student> findAll() {
        return students;
    }

    @GetMapping("/{id}")
    public Student findById(@PathVariable Long id) {
        return students.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @PostMapping
    public Student create(@RequestBody Student student) {
        student.setId(nextId++);
        students.add(student);
        return student;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        students.removeIf(s -> s.getId().equals(id));
    }
}
