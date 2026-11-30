package com.example.courses;

import javafx.beans.property.*;

import java.time.LocalDate;

public class Enrollment {
    public int getId() {
        return id.get();
    }

    public IntegerProperty idProperty() {
        return id;
    }

    public void setId(int id) {
        this.id.set(id);
    }

    public String getName() {
        return name.get();
    }

    public StringProperty nameProperty() {
        return name;
    }

    public void setName(String name) {
        this.name.set(name);
    }


    public String getSurname() {
        return surname.get();
    }
    public StringProperty surnameProperty() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname.set(surname);
    }



    public Course getCourse() {
        return course.get();
    }

    public ObjectProperty<Course> courseProperty() {
        return course;
    }

    public void setCourse(Course course) {
        this.course.set(course);
    }





    private IntegerProperty id =  new SimpleIntegerProperty();
    private StringProperty name =   new SimpleStringProperty();
    private StringProperty surname =  new SimpleStringProperty();

    public String getDate() {
        return date.get();
    }

    public StringProperty dateProperty() {
        return date;
    }

    public void setDate(String date) {
        this.date.set(date);
    }

    private StringProperty date = new SimpleStringProperty();
    private ObjectProperty<Course> course = new SimpleObjectProperty<>();


    public Enrollment(int id, String name, String surname, String date, Course course) {
        this.id.set(id);
        this.name.set(name);
        this.surname.set(surname);
        this.date.set(date);
        this.course.set(course);
    }


}
