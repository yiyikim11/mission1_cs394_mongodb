package com.school.nosql_app.repository;

import com.school.nosql_app.model.Student;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface StudentRepository extends MongoRepository<Student, String> {
	Optional<Student> findByStudentId(String studentId);
}