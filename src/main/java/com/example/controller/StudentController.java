/// StudentController is the API Layer in Spring Boot.
/// This class:receives HTTP requests ,maps URLs ,returns JSON responses ,connects frontend ↔ backend
/// Browser/Postman → HTTP Request → DispatcherServlet → StudentController → StudentService -> StudentRepository -> DB -> JSON Response

package com.example.controller;

import com.example.model.Student;
import com.example.service.StudentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

// @RestController:- This class handles REST APIs and returns JSON responses.
// Internally Combines :- @Controller (Spring MVC Controller) & @ResponseBody (Return JSON directly)
// Means:- Return JSON directly instead of JSP/HTML.

// Marks this class as REST API Controller →
@RestController

// Base URL for all APIs
// All endpoints now start with: /students
@RequestMapping("/students")
public class StudentController {

    // Spring automatically injects Service Layer object.
    @Autowired
    private StudentService studentService;

    /// GET ALL STUDENTS API
    // URL:
    // GET http://localhost:8080/students
    // Returns JSON Array of students.
    @GetMapping
    public List<Student> getAllStudents() throws SQLException {

        return studentService.getAllStudents();
    }

    /// GET STUDENT BY ID API
    // URL:
    // GET http://localhost:8080/students/1
    //
    // @PathVariable extracts value from URL.
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id) throws SQLException {

        return studentService.getStudentById(id);
    }

    /// ADD NEW STUDENT API
    // URL:
    // POST http://localhost:8080/students
    //
    // JSON Request Body Example:
    //
    // {
    //   "id": 1,
    //   "name": "Rahul",
    //   "course": "Spring Boot"
    // }
    //
    // @RequestBody converts:
    // JSON → Java Object (using Jackson automatically.)
    // JSON Request -> Jackson -> Student Object -> Controller -> Service ->Repository -> DB
    @PostMapping
    public Student addStudent(@RequestBody Student student) throws SQLException {

        return studentService.addStudent(student);
    }

    /// DELETE STUDENT API
    // URL:
    // DELETE http://localhost:8080/students/1
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) throws SQLException {

        return studentService.deleteStudent(id);
    }
}

        /*
        ===========================================================
                        CONTROLLER LAYER NOTES
        ===========================================================

        StudentController is the API Layer
        in Spring Boot Architecture.

                        Flow:

                        Client
                           ↓
                        Controller
                           ↓
                        Service
                           ↓
                        Repository
                           ↓
                        Database


        ===========================================================
        WHAT CONTROLLER DOES
        ===========================================================

        Controller handles:
        - HTTP Requests
        - API Endpoints
        - URLs
        - Request/Response Handling

        Controller receives requests from:
        - Browser
        - Postman
        - React Frontend
        - Mobile App

        Controller returns:
        - JSON Response
        - HTTP Status Codes


        ===========================================================
        @RestController
        ===========================================================

        @RestController combines:

        - @Controller
        - @ResponseBody

        Meaning:
        Spring Boot automatically returns JSON
        instead of JSP/HTML pages.


        ===========================================================
        @RequestMapping("/students")
        ===========================================================

        Sets Base URL for all APIs.

        Example:

        /students
        /students/1

        All APIs inside controller now start with:
        /students


        ===========================================================
        @GetMapping
        ===========================================================

        Used for READ operations.

        Example:

        GET /students

        Used to fetch data from database.


        ===========================================================
        @PostMapping
        ===========================================================

        Used for CREATE operations.

        Example:

        POST /students

        Used to insert new data into database.


        ===========================================================
        @DeleteMapping
        ===========================================================

        Used for DELETE operations.

        Example:

        DELETE /students/1

        Used to delete data from database.


        ===========================================================
        @PathVariable
        ===========================================================

        Extracts value directly from URL.

        Example:

        @GetMapping("/{id}")

        URL:
        GET /students/1

        Here:
        id = 1


        ===========================================================
        @RequestBody
        ===========================================================

        Converts JSON Request into Java Object.

        Example JSON:

        {
          "id":1,
          "name":"Rahul",
          "course":"Spring Boot"
        }

        Spring converts JSON → Student Object automatically.


        ===========================================================
        REAL API FLOW
        ===========================================================

        Frontend / Postman
                ↓
        HTTP Request
                ↓
        Controller
                ↓
        Service
                ↓
        Repository
                ↓
        Database
                ↓
        JSON Response


        ===========================================================
        IMPORTANT CONCEPT
        ===========================================================

        Controller
        → Handles API Layer

        Service
        → Handles Business Logic

        Repository
        → Handles Database Operations


        This structure is called:

        - Layered Architecture
        OR
        - 3-Tier Architecture

        in Spring Boot.

        ===========================================================
        */