package com.anwesha.student_management;
import org.springframework.http.ResponseEntity;
import com.anwesha.student_management.service.StudentService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
public class HelloController {

    private final StudentService studentService;

    // Constructor Injection
    public HelloController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/hello/{name}")
    public String sayHello(@PathVariable String name) {
        return "Hello, " + name + "!";
    }

    @GetMapping("/student")
    public String getStudent(
            @RequestParam String name,
            @RequestParam(defaultValue = "18") int age) {

        return "Student Name: " + name + ", Age: " + age;
    }

    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @PostMapping("/students")
    public String addStudent(@Valid @RequestBody Student student) {
        return studentService.addStudent(student);
    }

    @GetMapping("/students/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable int id) {

        Student student = studentService.getStudentById(id);

        if (student != null) {
            return ResponseEntity.ok(student);
        }

        return ResponseEntity.status(404).body("Student not found!");
    }

    @DeleteMapping("/students/{id}")
    public String deleteStudent(@PathVariable int id) {
        return studentService.deleteStudent(id);
    }

    @PutMapping("/students/{id}")
    public String updateStudent(@PathVariable int id,@Valid @RequestBody Student updatedStudent) {

        return studentService.updateStudent(id, updatedStudent);
    }
}