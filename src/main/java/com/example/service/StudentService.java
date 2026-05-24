/// Service Layer is the Business Logic Layer in Spring Boot.
/// It acts as middle layer between Controller and Repository.
/// Service handles:- Validation, Business Logic, Calculations.
/// Controller → Service → Repository → Database

//    Spring Boot Starts
//           ↓
//    Scans Packages
//           ↓
//    Finds @Repository
//           ↓
//    Creates Repository Bean
//           ↓
//    Finds @Service
//           ↓
//    Injects Repository into Service

package com.example.service;

import com.example.model.Student;
import com.example.repository.StudentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

// → Marks this class as Service Layer class(Bean)(Spring Bean).
// Spring automatically stores it inside:IOC Container
// IOC = Inversion Of Control -> Spring controls object creation instead of programmer
@Service
public class StudentService {

    // Spring automatically injects Repository object ,injects dependency
    // This is:Dependency Injection (DI)
    @Autowired
    private StudentRepository studentRepository;

    /// GET ALL STUDENTS
    // Flow: Service → Repository → Database
    public List<Student> getAllStudents() throws SQLException {

        return studentRepository.getAllStudents();
    }

    /// GET STUDENT BY ID
    public Student getStudentById(int id) throws SQLException {

        return studentRepository.getStudentById(id);
    }

    /// ADD NEW STUDENT
    public Student addStudent(Student student) throws SQLException {

        // Business Logic can be added here later.
        // Example:
        // - Duplicate Check
        // - Email Validation
        // - Age Validation

        return studentRepository.addStudent(student);
    }

    /// DELETE STUDENT
    public String deleteStudent(int id) throws SQLException {

        return studentRepository.deleteStudent(id);
    }
}


//            ===========================================================
//            SERVICE LAYER NOTES
//            ===========================================================
//
//            StudentService is the Business Logic Layer
//            in Spring Boot Architecture.
//
//            Flow:
//
//            Controller
//                ↓
//            Service
//                ↓
//            Repository
//                ↓
//            Database
//
//
//            ===========================================================
//            WHAT SERVICE LAYER DOES
//            ===========================================================
//
//            Service layer acts as middle layer between:
//                    - Controller
//            - Repository
//
//            Service handles:
//                    - Business Logic
//            - Validation
//            - Calculations
//            - Rules
//            - Data Processing
//
//            With Service Layer:
//                    - Clean Architecture
//            - Better Separation of Concerns
//            - Easier Maintenance
//            - Better Scalability
//
//
//            ===========================================================
//            EXAMPLE FLOW
//            ===========================================================
//
//            GET /students
//                   ↓
//            Controller receives API request
//                   ↓
//            Controller calls Service
//                   ↓
//            Service processes business logic
//                   ↓
//            Service calls Repository
//                   ↓
//            Repository executes SQL Query
//                   ↓
//            Database returns rows
//                   ↓
//            Repository converts rows into Objects
//                   ↓
//            Service returns Objects to Controller
//                   ↓
//            Spring Boot converts Objects into JSON
//                   ↓
//            JSON Response sent to Client
//
//
//            ===========================================================
//            COMMON TASKS DONE INSIDE SERVICE LAYER
//            ===========================================================
//
//                    - Validation
//            - Duplicate Checking
//            - Age Validation
//            - Email Validation
//            - Calculations
//            - Data Formatting
//            - Calling Multiple Repositories
//            - Applying Business Rules
//
//
//            ===========================================================
//            IMPORTANT CONCEPT
//            ===========================================================
//
//            Controller
//            → Handles API Layer
//
//                    Service
//            → Handles Business Logic
//
//                    Repository
//            → Handles Database Operations
//
//
//            This structure is called:
//
//                    - Layered Architecture
//            OR
//            - 3-Tier Architecture
//             → Marks this class as Service Layer class.
