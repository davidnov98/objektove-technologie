package com.example.courses;

import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class HelloController {
    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("d. M. yyyy");
    private final String URL = "jdbc:mysql://localhost:3306/course";
    private final String USERNAME = "root";
    private final String PASSWORD = "";
    @FXML
    private TableView<Enrollment> tv1;
    @FXML
    private TableColumn<Enrollment, String> tcName;
    @FXML
    private TableColumn<Enrollment, String> tcSurname;
    @FXML
    private TableColumn<Enrollment, Course> tcCourse;
    @FXML
    private TableColumn<Enrollment, String> tcDate;

    @FXML
    private TextField tfName, tfSurname;
    @FXML
    private DatePicker dp1;
    @FXML
    private ComboBox<Course> cbCourse;

    private ObservableList<Course> coursesList = FXCollections.observableArrayList();
    private ObservableList<Enrollment> enrollmentsList = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        cbCourse.setItems(coursesList);
        tv1.setItems(enrollmentsList);

        tcName.setCellValueFactory(c->c.getValue().nameProperty());
        tcSurname.setCellValueFactory(c->c.getValue().surnameProperty());
        tcCourse.setCellValueFactory(c->c.getValue().courseProperty());
        tcDate.setCellValueFactory(c->c.getValue().dateProperty());
        tv1.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null)
                fillPanel(newValue);
            else
                clearPanel();
        });
        getCourses();
        getEnrollments();
    }
    @FXML
    private void getEnrollments() {

        enrollmentsList.clear();
        String sql = "SELECT e.id AS id, e.name AS name, e.surname AS surname, e.date AS date, c.id AS course_id," +
                " c.name AS course_name FROM enrollment e JOIN course c ON c.id = e.course_id;";
        try {
            Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            PreparedStatement ps =  conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String date = rs.getString("date");


                Course c = new Course(rs.getInt("course_id"), rs.getString("course_name"));
                Enrollment e = new Enrollment(rs.getInt("id"),
                        rs.getString("name"), rs.getString("surname"),
                        date, c);

                enrollmentsList.add(e);

            }
            rs.close();
            ps.close();
            conn.close();

        }catch (SQLException e){
            System.out.println("SQLException: " + e.getMessage());
        }
    }
    private void getCourses() {

        coursesList.clear();
        String sql = "SELECT id AS course_id, name AS course_name FROM course;";
        try {
            Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            PreparedStatement ps =  conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Course c = new Course(rs.getInt("course_id"), rs.getString("course_name"));


                coursesList.add(c);

            }
            rs.close();
            ps.close();
            conn.close();

        }catch (SQLException e){
            System.out.println("SQLException: " + e.getMessage());
        }
    }

    @FXML
    private void fillPanel(Enrollment e) {

        tfName.setText(e.getName());
        tfSurname.setText(e.getSurname());

        LocalDate ld = LocalDate.parse(e.getDate(), dtf);
        dp1.setValue(ld);
        for (Course c : coursesList) {
            if (c.getId() == e.getCourse().getId()) {
                cbCourse.setValue(c);
            }
        }
    }

    @FXML
    private void clearPanel() {
        tfName.clear();
        tfSurname.clear();
        cbCourse.getSelectionModel().clearSelection();
        dp1.setValue(null);
    }
    @FXML
    private void add() {
        String sql = "INSERT INTO `enrollment` (name, surname, date, course_id) VALUES\n" +
                "(?, ?, ?, ?);";

        try {
            Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            PreparedStatement ps =  conn.prepareStatement(sql);
            ps.setString(1, tfName.getText());
            ps.setString(2, tfSurname.getText());
            ps.setString(3, dp1.getValue().format(dtf));
            ps.setInt(4, cbCourse.getValue().getId());
            ps.executeUpdate();
            ps.close();
            conn.close();
        }catch (SQLException e) {
            System.out.println("SQLException: " + e.getMessage());
        }
        getEnrollments();
        getCourses();
    }
    @FXML
    private void update() {
        if (tv1.getSelectionModel().getSelectedItem() == null) {
            return;
        }
        int currentID = tv1.getSelectionModel().getSelectedItem().getId();
        String sql = "UPDATE enrollment SET name=?, surname=?, date=?, course_id=? WHERE id=?;";
        try {
            Connection con =  DriverManager.getConnection(URL, USERNAME, PASSWORD);
            PreparedStatement ps =  con.prepareStatement(sql);
            ps.setString(1, tfName.getText());
            ps.setString(2, tfSurname.getText());
            ps.setString(3, dp1.getValue().format(dtf));
            ps.setInt(4, cbCourse.getValue().getId());
            ps.setInt(5, currentID);
            ps.executeUpdate();
            ps.close();
            con.close();
        }catch (SQLException e) {
            System.out.println("SQLException: " + e.getMessage());
        }
        getCourses();
        getEnrollments();
    }
    @FXML
    private void remove() {
        if (tv1.getSelectionModel().getSelectedItem() == null) {
            return;
        }
        int currentID = tv1.getSelectionModel().getSelectedItem().getId();
        Alert alr =  new Alert(Alert.AlertType.WARNING, "Are you sure you want to remove this enrollment?",
                ButtonType.YES, ButtonType.NO);
        if (!alr.showAndWait().isPresent() ||  alr.getResult() != ButtonType.YES) {
            return;
        }
        String sql = "DELETE FROM enrollment WHERE id=?;";
        try {
            Connection con =  DriverManager.getConnection(URL, USERNAME, PASSWORD);
            PreparedStatement ps =  con.prepareStatement(sql);
            ps.setInt(1, currentID);
            ps.executeUpdate();
            ps.close();
            con.close();
            getCourses();
            getEnrollments();
        }catch (SQLException e) {
            System.out.println("SQLException: " + e.getMessage());
        }
    }
}
