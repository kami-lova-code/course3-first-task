package ru.hogwarts.school.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.service.StudentService;

import java.util.Collection;
import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return studentService.createStudent(student);
    }

    @GetMapping("{id}")
    public ResponseEntity<Student> getStudent(@PathVariable long id) {
        Student student = studentService.findStudent(id);
        if (student == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(student);
    }

    @PutMapping
    public ResponseEntity<Student> editStudent(@RequestBody Student student) {
        Student foundstudent = studentService.editStudent(student);
        if (foundstudent == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(foundstudent);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/by-age")
    public Collection<Student> findByAge(@RequestParam int age) {
        return studentService.findByAge(age);
    }

    @GetMapping("/by-age/between")
    public Collection<Student> findByAgeBetween(@RequestParam int min,int max) {
        return studentService.findByAgeBetween(min,max);
    }

    @GetMapping("/names")
    public Collection<String> getAllStudentNames() {
        return studentService.getAllStudentNames();
    }

    @GetMapping("/name-contains")
    public Collection<Student> findByNamePart(@RequestParam String part) {
        return studentService.findByNamePart(part);
    }

    @GetMapping("/age-less-than-id")
    public Collection<Student> findByAgeLessThanId() {
        return studentService.findByAgeLessThanId();
    }

    @GetMapping("/sorted-by-age")
    public Collection<Student> getStudentsSortedByAge() {
        return studentService.getAllStudentsSortedByAge();
    }

    @GetMapping("/by-faculty/{facultyId}")
    public List<Student> findByFaculty(@PathVariable Long facultyId) {
        return studentService.findByFaculty(facultyId);
    }

    @GetMapping("/{id}/faculty")
    public ResponseEntity<Faculty> getFacultyOfStudent(@PathVariable Long id) {
        Faculty faculty = studentService.getFacultyByStudentId(id);
        return faculty != null
                ? ResponseEntity.ok(faculty)
                : ResponseEntity.notFound().build();
    }

    @GetMapping
    public Collection<Student> getAllStudents() {
        return studentService.getAllStudents();
    }
}
