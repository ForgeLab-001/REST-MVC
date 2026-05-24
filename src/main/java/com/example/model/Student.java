/// MODEL CLASS :-represents the application's data and business object. Ex:- real-world data, database table structure ,JSON structure
/// Also called:Entity , POJO = Plain Old Java Object , Java Bean

//Student object: Spring Boot automatically converts :- JSON-> Java Object & Vice Verca  Using Jackson
//        {
//        "id": 1,
//        "name": "Usaid",
//        "course": "Java"
//        }
// This JSON will become a Java object.

package com.example.model;

/// Student -> MODEL CLASS
public class Student {

    private int id;
    private String name;
    private String course;

//     DEFAULT CONSTRUCTOR
//     Required by Spring/Jackson.Jackson uses this constructor internally while converting JSON → Java Object
    public Student() {}

///    PARAMETERIZED CONSTRUCTOR
    public Student(int id, String name, String course) {

        this.id = id;
        this.name = name;
        this.course = course;
    }


/// Encapsulation:-
// Getter Method for ID (View Only as Variables are set as PRivate)
    public int getId() {
        return id;
    }

//  SETTER for ID
    public void setId(int id) {
        this.id = id;
    }

// Getter for Name
    public String getName() {
        return name;
    }


//  SETTER for Name
    public void setName(String name) {
        this.name = name;
    }

// GETTER for Course
    public String getCourse() {

        return course;
    }

//  SETTER for Course
    public void setCourse(String course) {

        this.course = course;
    }

    /*
     * OPTIONAL:
     * Useful for printing object in console/logs
     */
    @Override
    public String toString() {

        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", course='" + course + '\'' +
                '}';
    }
}

//  WHY GETTERS & SETTERS?
//  Spring/Jackson internally uses them.
//  Example:
//        {
//        "id": 1
//        }
//  Internally becomes: student.setId(1);
//  JACKSON:- Jackson is a Java library for:Conversion
//        | Conversion         | Example      |
//        | ------------------ | ------------ |
//        | JSON → Java Object | Request Body |
//        | Java Object → JSON | API Response |

