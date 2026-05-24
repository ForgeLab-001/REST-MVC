/// StudentRepository is the database layer in a Spring Boot application.
/// It:- Connect to database, Run SQL queries, Perform CRUD operations.
/// Repository talks directly with MySQL/PostgreSQL/etc.
/// Controller  →  Repository  →  Database

package com.example.repository;

import com.example.model.Student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

// → Marks this class as database class ,Database Layer Bean (Java Bean).
@Repository
public class StudentRepository {

    // DataSource is: connection manager & connection pool manager
    // Spring automatically injects DataSource object.
    // DataSource manages DB Connections & Connection Pooling.
    @Autowired
    private DataSource dataSource;

    /// Creating Method that returns multiple Student objects.
    public List<Student> getAllStudents() throws SQLException {

        // List to store students from database
        List<Student> students = new ArrayList<>();

        // SQL Query
        String sql = "SELECT * FROM students";

        // Create Connection
        Connection connection = dataSource.getConnection();

        // Prepare Statement
        PreparedStatement statement = connection.prepareStatement(sql);

        /// READ
        // Store Result in ResultSet
        ResultSet resultSet = statement.executeQuery();

        // Process Result
        while (resultSet.next()) {

            Student student = new Student(); // Create Student object

            // Set values from DB columns
            student.setId(resultSet.getInt("id"));

            student.setName(resultSet.getString("name"));

            student.setCourse(resultSet.getString("course"));

            students.add(student); // Add to list
        }

        // Close Resources
        resultSet.close();
        statement.close();
        connection.close();

        return students;
    }

    /// GET Method → Get Single Student By ID
    public Student getStudentById(int id) throws SQLException {

        // SQL Query
        String sql = "SELECT * FROM students WHERE id = ?";

        // Create Connection
        Connection connection = dataSource.getConnection();

        // Prepare Statement
        PreparedStatement statement = connection.prepareStatement(sql);

        // Setting Parameter Later (Prepared Statement)
        statement.setInt(1, id);

        // Execute Query
        ResultSet resultSet = statement.executeQuery();

        // Process Result if Record Found
        if (resultSet.next()) {

            Student student = new Student();

            student.setId(resultSet.getInt("id"));

            student.setName(resultSet.getString("name"));

            student.setCourse(resultSet.getString("course"));

            // Close Resources
            resultSet.close();
            statement.close();
            connection.close();

            return student;
        }

        // Close Resources
        resultSet.close();
        statement.close();
        connection.close();

        return null;
    }

    /// ADD NEW STUDENT
    public Student addStudent(Student student) throws SQLException {

        // SQL INSERT Query
        String sql =
                "INSERT INTO students(id, name, course) VALUES (?, ?, ?)";

        // Create Connection
        Connection connection = dataSource.getConnection();

        // Prepare Statement
        PreparedStatement statement =
                connection.prepareStatement(sql);

        // Replace placeholders with actual values
        statement.setInt(1, student.getId());

        statement.setString(2, student.getName());

        statement.setString(3, student.getCourse());

        /// CREATE
        // Execute INSERT query
        statement.executeUpdate();

        // Close Resources
        statement.close();
        connection.close();

        return student;
    }

    /// DELETE STUDENT
    public String deleteStudent(int id) throws SQLException {

        // SQL DELETE Query
        String sql = "DELETE FROM students WHERE id = ?";

        // Create Connection
        Connection connection = dataSource.getConnection();

        // Prepare Statement
        PreparedStatement statement =
                connection.prepareStatement(sql);

        // Set ID parameter
        statement.setInt(1, id);

        /// DELETE
        // Execute DELETE query
        statement.executeUpdate();

        // Close Resources
        statement.close();
        connection.close();

        return "Student Deleted Successfully";
    }
}

            /*
            ===========================================================
                             SPRING BOOT JDBC FLOW
            ===========================================================

            API Request
                  ↓
            Controller
                  ↓
            Service
                  ↓
            Repository
                  ↓
            SQL Query
                  ↓
            ResultSet
                  ↓
            Student Objects
                  ↓
            JSON Response


            ===========================================================
            1. API REQUEST
            ===========================================================

            Client sends HTTP request.

            Example:
            GET /students

            Request can come from:
            - Browser
            - Postman
            - React Frontend
            - Mobile App


            ===========================================================
            2. CONTROLLER LAYER
            ===========================================================

            Controller receives HTTP request.

            Example:

            @GetMapping("/students")
            public List<Student> getStudents()

            Controller Handles:
            - URLs
            - API Endpoints
            - Request/Response

            Controller calls Service layer.


            ===========================================================
            3. SERVICE LAYER
            ===========================================================

            Service contains business logic.

            Example:

            return studentService.getAllStudents();

            Service acts as middle layer between:
            - Controller
            - Repository

            Used for:
            - Validation
            - Calculations
            - Business Rules


            ===========================================================
            4. REPOSITORY LAYER
            ===========================================================

            Repository talks directly with database.

            Example SQL:
            SELECT * FROM students

            Repository Handles:
            - SQL Queries
            - JDBC
            - CRUD Operations


            ===========================================================
            5. SQL QUERY
            ===========================================================

            SQL query runs inside database.

            Example:

            SELECT * FROM students;

            Database returns rows/data.


            ===========================================================
            6. RESULTSET
            ===========================================================

            JDBC stores database rows inside ResultSet.

            Example Data:

            id   | name   | course
            --------------------------------
            1    | Rahul  | Java
            2    | Priya  | Spring


            ===========================================================
            7. STUDENT OBJECTS
            ===========================================================

            Rows are converted into Java objects.

            Example:

            Student student = new Student();

            Database rows → Java Objects


            ===========================================================
            8. JSON RESPONSE
            ===========================================================

            Spring Boot automatically converts Java objects into JSON.

            Example JSON:

            [
              {
                "id":1,
                "name":"Rahul",
                "course":"Java"
              }
            ]

            JSON response is sent back to frontend/client.


            ===========================================================
            REAL VISUALIZATION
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
            MySQL Database
                    ↓
            Rows Returned
                    ↓
            ResultSet
                    ↓
            Student Java Objects
                    ↓
            Spring Boot Converts to JSON
                    ↓
            HTTP Response


===========================================================
IMPORTANT CONCEPT
===========================================================

Controller
→ Handles API Layer

Service
→ Handles Business Logic

Repository
→ Handles Database Operations


This architecture is called:

- Layered Architecture
OR
- 3-Tier Architecture

in Spring Boot.

===========================================================
*/





