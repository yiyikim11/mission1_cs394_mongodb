package com.school.nosql_app.controller;

import com.school.nosql_app.model.CourseRegistration;
import com.school.nosql_app.model.Student;
import com.school.nosql_app.repository.CourseRegistrationRepository;
import com.school.nosql_app.repository.StudentRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class AppController {

    public record StudentCourseView(
            String courseTitle,
            String courseCode,
            String studentId,
            String fullName,
            String email
    ) {
    }

    private final StudentRepository studentRepository;
    private final CourseRegistrationRepository courseRegistrationRepository;

    public AppController(StudentRepository studentRepository,
                         CourseRegistrationRepository courseRegistrationRepository) {
        this.studentRepository = studentRepository;
        this.courseRegistrationRepository = courseRegistrationRepository;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("studentCount", studentRepository.count());
        model.addAttribute("registrationCount", courseRegistrationRepository.count());
        return "index";
    }

    @GetMapping("/students/new")
    public String showStudentForm(Model model) {
        model.addAttribute("student", new Student());
        return "student-form";
    }

    @PostMapping("/students")
    public String saveStudent(@ModelAttribute Student student) {
        studentRepository.save(student);
        return "redirect:/report";
    }

    @GetMapping("/courses/new")
    public String showCourseForm(Model model) {
        model.addAttribute("registration", new CourseRegistration());
        model.addAttribute("students", studentRepository.findAll());
        return "course-form";
    }

    @PostMapping("/courses")
    public String saveCourse(@ModelAttribute("registration") CourseRegistration registration) {
        courseRegistrationRepository.save(registration);
        return "redirect:/report";
    }

    @GetMapping("/report")
    public String showReport(Model model) {
        model.addAttribute("students", studentRepository.findAll());
        List<CourseRegistration> registrations = courseRegistrationRepository.findAllByOrderByCourseTitleAsc();
        model.addAttribute("registrations", registrations);

        List<StudentCourseView> studentCourseViews = new ArrayList<>();
        for (CourseRegistration registration : registrations) {
            Student student = studentRepository.findByStudentId(registration.getStudentId()).orElse(null);
            studentCourseViews.add(new StudentCourseView(
                    registration.getCourseTitle(),
                    registration.getCourseCode(),
                    registration.getStudentId(),
                    student != null ? student.getFullName() : "-",
                    student != null ? student.getEmail() : "-"
            ));
        }

        model.addAttribute("studentCourseViews", studentCourseViews);
        return "report";
    }
}