package ru.hogwarts.school.repository;

import java.util.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.hogwarts.school.model.Student;


public interface StudentRepository extends JpaRepository<Student, Long> {
    Collection<Student> findByAge(int age);

    Collection<Student> findByAgeBetween(int min, int max);

    Collection<Student> findByNameContainingIgnoreCase(String part);

    @Query("SELECT s FROM Student s WHERE s.age < s.id")
    Collection<Student> findByAgeLessThanId();

    Collection<Student> findByOrderByAgeAsc();

    List<Student> findByFacultyId(Long facultyId);


}

