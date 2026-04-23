package com.school.nosql_app.repository;

import com.school.nosql_app.model.CourseRegistration;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface CourseRegistrationRepository extends MongoRepository<CourseRegistration, String> {
	List<CourseRegistration> findAllByOrderByCourseTitleAsc();
	List<CourseRegistration> findByCourseCodeIgnoreCase(String courseCode);
}