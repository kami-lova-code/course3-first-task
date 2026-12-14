package ru.hogwarts.school.model;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {



    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "students_seq")
    @SequenceGenerator(name = "student_seq", sequenceName = "student_seq",allocationSize = 50)
    private Long id;

    private String name;

    private int age;

    public Student() {}

    public Student(String name,int age) {
        this.name = name;
        this.age = age;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

}
