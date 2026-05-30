package com.example.studentrecords;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Controller {
    @FXML private TextField txtName;
    @FXML private TextField txtCourse;
    @FXML private ChoiceBox<YearLevel> cbYear;
    @FXML private TableView<Student> table;
    @FXML private TableColumn<Student, Integer> colId;
    @FXML private TableColumn<Student, String> colName;
    @FXML private TableColumn<Student, String> colCourse;
    @FXML private TableColumn<Student, String> colYear;

    private final ObservableList<Student> students = FXCollections.observableArrayList();
    private Connection conn;
    private int selectedId = -1;

    @FXML
    private void initialize() {
        cbYear.getItems().setAll(YearLevel.values());

        colId.setCellValueFactory(data -> data.getValue().idProperty().asObject());
        colName.setCellValueFactory(data -> data.getValue().nameProperty());
        colCourse.setCellValueFactory(data -> data.getValue().courseProperty());
        colYear.setCellValueFactory(data -> data.getValue().yearLevelProperty());
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        table.setItems(students);

        table.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, selected) -> {
            if (selected != null) {
                selectedId = selected.getId();
                txtName.setText(selected.getName());
                txtCourse.setText(selected.getCourse());
                cbYear.setValue(YearLevel.fromDisplayName(selected.getYearLevel()));
            }
        });

        try {
            conn = DBConnection.connect();
            loadData();
        } catch (SQLException e) {
            showError("Database Connection Failed", e.getMessage());
        }
    }

    @FXML
    private void addStudent() {
        if (!validateInputs()) {
            return;
        }

        String query = "INSERT INTO students(name, course, year_level) VALUES (?, ?, ?)";
        try (PreparedStatement pst = conn.prepareStatement(query)) {
            pst.setString(1, txtName.getText().trim());
            pst.setString(2, txtCourse.getText().trim());
            pst.setString(3, cbYear.getValue().toString());
            pst.executeUpdate();

            loadData();
            clearFields();
            showInfo("Student Added", "The student record was added successfully.");
        } catch (SQLException e) {
            showError("Add Failed", e.getMessage());
        }
    }

    @FXML
    private void updateStudent() {
        if (!requireSelection() || !validateInputs()) {
            return;
        }

        String query = "UPDATE students SET name=?, course=?, year_level=? WHERE id=?";
        try (PreparedStatement pst = conn.prepareStatement(query)) {
            pst.setString(1, txtName.getText().trim());
            pst.setString(2, txtCourse.getText().trim());
            pst.setString(3, cbYear.getValue().toString());
            pst.setInt(4, selectedId);
            pst.executeUpdate();

            loadData();
            clearFields();
            showInfo("Student Updated", "The selected student record was updated successfully.");
        } catch (SQLException e) {
            showError("Update Failed", e.getMessage());
        }
    }

    @FXML
    private void deleteStudent() {
        if (!requireSelection()) {
            return;
        }

        String query = "DELETE FROM students WHERE id=?";
        try (PreparedStatement pst = conn.prepareStatement(query)) {
            pst.setInt(1, selectedId);
            pst.executeUpdate();

            loadData();
            clearFields();
            showInfo("Student Deleted", "The selected student record was deleted successfully.");
        } catch (SQLException e) {
            showError("Delete Failed", e.getMessage());
        }
    }

    @FXML
    private void clearFields() {
        txtName.clear();
        txtCourse.clear();
        cbYear.setValue(null);
        table.getSelectionModel().clearSelection();
        selectedId = -1;
    }

    private void loadData() {
        if (conn == null) {
            return;
        }

        students.clear();
        String query = "SELECT id, name, course, year_level FROM students ORDER BY id";
        try (Statement statement = conn.createStatement();
             ResultSet rs = statement.executeQuery(query)) {
            while (rs.next()) {
                students.add(new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("course"),
                        rs.getString("year_level")
                ));
            }
        } catch (SQLException e) {
            showError("Load Failed", e.getMessage());
        }
    }

    private boolean validateInputs() {
        if (conn == null) {
            showError("No Database Connection", "Check PostgreSQL and database credentials, then restart the app.");
            return false;
        }
        if (txtName.getText().isBlank() || txtCourse.getText().isBlank() || cbYear.getValue() == null) {
            showError("Missing Input", "Name, course, and year level are required.");
            return false;
        }
        return true;
    }

    private boolean requireSelection() {
        if (selectedId < 0) {
            showError("No Student Selected", "Select a student record from the table first.");
            return false;
        }
        return true;
    }

    private void showInfo(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, message, ButtonType.OK);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.showAndWait();
    }

    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message, ButtonType.OK);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.showAndWait();
    }
}
