package ru.hogwarts.school.service;

import org.springframework.stereotype.Service;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.repository.StudentRepository;

import java.util.Collection;
import java.util.stream.Collectors;
import java.util.List;


@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    public Student findStudent(long id) {
        return studentRepository.findById(id).orElse(null);
    }

    public Student editStudent(Student student) {
        return studentRepository.save(student);
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    public Collection<Student> findByAge(int age) {
        return studentRepository.findByAge(age);
    }

    public Collection<String> getAllStudentNames() {
        return studentRepository.findAll().stream()
                .map(Student::getName)
                .collect(Collectors.toList());
    }

    public Collection<Student> findByAgeBetween(int min, int max) {
        return studentRepository.findByAgeBetween(min, max);
    }

    public Collection<Student> findByNamePart(String part) {
        return studentRepository.findByNameContainingIgnoreCase(part);
    }

    public Collection<Student> findByAgeLessThanId() {
        return studentRepository.findByAgeLessThanId();
    }

    public Collection<Student> getAllStudentsSortedByAge() {
        return studentRepository.findByOrderByAgeAsc();
    }

    public List<Student> findByFaculty(Long facultyId) {
        return studentRepository.findByFacultyId(facultyId);
    }

    public Faculty getFacultyByStudentId(Long id) {
        return studentRepository.findById(id)
                .map(Student::getFaculty)
                .orElse(null);
    }

    public Collection<Student> getAllStudents() {
        return studentRepository.findAll();
    }
}
