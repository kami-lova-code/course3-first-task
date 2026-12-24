package ru.hogwarts.school.service;

import org.springframework.stereotype.Service;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.repository.FacultyRepository;

import java.util.Collection;
import java.util.List;
import java.util.Set;

@Service
public class FacultyService {

    private final FacultyRepository facultyRepository;

    public FacultyService(FacultyRepository facultyRepository) {
        this.facultyRepository = facultyRepository;

    }

    public Faculty createFaculty(Faculty faculty) {
        return facultyRepository.save(faculty);
    }

    public Faculty findFaculty(Long id) {
        return facultyRepository.findById(id).orElse(null);
    }

    public Faculty editFaculty(Faculty faculty) {
        return facultyRepository.save(faculty);
    }

    public void deleteFaculty(Long id) {
        facultyRepository.deleteById(id);
    }

    public Collection<Faculty> findByNameOrColor(String part) {
        return facultyRepository. findByNameContainingIgnoreCaseOrColorContainingIgnoreCase(part,part);
    }

    public Collection<Student> getStudentsOfFaculty(Long id) {
        return facultyRepository.findById(id)
                .map(Faculty::getStudents)
                .orElse(Set.of());
    }

    public Collection<Faculty> getAllFaculties() {
        return facultyRepository.findAll();
    }
}
