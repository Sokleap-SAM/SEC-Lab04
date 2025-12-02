package com.example;

import javafx.beans.binding.Bindings;
import javafx.collections.ListChangeListener;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

/**
 * StudentController class that acts as the Controller in the MVVM pattern.
 * This class handles the interaction between the View (FXML) and the ViewModel.
 */
public class StudentController implements Initializable {

    @FXML
    private TextField firstNameField;

    @FXML
    private TextField lastNameField;

    @FXML
    private TextField emailField;

    @FXML
    private Label fullNameLabel;

    @FXML
    private Button saveButton;

    @FXML
    private Button clearButton;

    @FXML
    private ListView<Student> studentListView;

    @FXML
    private Button deleteButton;

    @FXML
    private Label studentCountLabel;

    @FXML
    private DatePicker birthDatePicker;

    @FXML
    private ComboBox<String> sortComboBox;

    @FXML
    private CheckBox ascendingCheckBox;

    @FXML
    private TextField searchField;

    private StudentViewModel viewModel;

    public StudentController() {
        this.viewModel = new StudentViewModel();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        setupDataBinding();
        setupEventHandlers();
        setupSorting();
        setupListView();
        birthDatePicker.setValue(null);
    }

    /**
     * Sets up the data binding between View controls and ViewModel properties.
     * This is the key aspect of the MVVM pattern in JavaFX.
     */

    private void setupSorting() {
        // 1. Populate the ComboBox with sortable fields
        sortComboBox.getItems().addAll("First Name", "Last Name", "Email", "Birth Date");

        // 2. Add Listener: When a new item is selected, tell the ViewModel to sort
        sortComboBox.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                viewModel.sortStudentsBy(newVal);
            }
        });

        // 3. Add Listener to the CheckBox state change
        ascendingCheckBox.selectedProperty().addListener((obs, oldVal, newVal) -> {
            // Trigger sort when descending checkbox changes, using the currently selected
            // field
            String currentSortField = sortComboBox.getSelectionModel().getSelectedItem();
            if (currentSortField != null) {
                viewModel.sortStudentsBy(currentSortField);
            }
        });

        // 4. Set a default sort order and trigger initial sort
        sortComboBox.getSelectionModel().select("Last Name");
    }

    private void setupDataBinding() {
        // Bidirectional binding for text fields
        firstNameField.textProperty().bindBidirectional(viewModel.firstNameProperty());
        lastNameField.textProperty().bindBidirectional(viewModel.lastNameProperty());
        emailField.textProperty().bindBidirectional(viewModel.emailProperty());
        birthDatePicker.valueProperty().bindBidirectional(viewModel.birthDateProperty());
        ascendingCheckBox.selectedProperty().bindBidirectional(viewModel.ascendingProperty());
        searchField.textProperty().bindBidirectional(viewModel.searchQueryProperty());

        // Bind full name label to computed property from ViewModel
        fullNameLabel.textProperty().bind(Bindings.createStringBinding(
                () -> {
                    String fullName = viewModel.getFullName();
                    return fullName.isEmpty() ? "Full Name: " : "Full Name: " + fullName;
                },
                viewModel.firstNameProperty(),
                viewModel.lastNameProperty()));

        // Bind save button enabled state to form validation
        saveButton.disableProperty().bind(Bindings.createBooleanBinding(
                () -> !viewModel.isValidStudent(),
                viewModel.firstNameProperty(),
                viewModel.lastNameProperty(),
                viewModel.emailProperty(),
                viewModel.birthDateProperty()));

        // Bind delete button enabled state to list selection
        deleteButton.disableProperty().bind(
                studentListView.getSelectionModel().selectedItemProperty().isNull());

        // Bind Student count label
        studentCountLabel.textProperty().bind(Bindings.createStringBinding(
                () -> "Total Students: " + viewModel.getStudentCount(),
                viewModel.getStudents()));
    }

    /**
     * Sets up event handlers for buttons and other controls.
     */
    private void setupEventHandlers() {
        // Save button handler
        saveButton.setOnAction(event -> handleSaveStudent());

        // Clear button handler
        clearButton.setOnAction(event -> handleClearForm());

        // Delete button handler
        deleteButton.setOnAction(event -> handleDeleteStudent());

        // Double-click on list item to edit
        studentListView.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                Student selectedStudent = studentListView.getSelectionModel().getSelectedItem();
                if (selectedStudent != null) {
                    handleEditStudent(selectedStudent);
                }
            }
        });
    }

    /**
     * Sets up the ListView to display Students from the ViewModel.
     */
    private void setupListView() {
        studentListView.setItems(viewModel.getSortedStudents());

        // Add listener to update UI when list changes
        viewModel.getStudents().addListener((ListChangeListener<Student>) change -> {
            // This will trigger the binding update for Student count
        });
    }

    /**
     * Handles the Save Student button action.
     * This method is referenced in the FXML file.
     */
    @FXML
    private void handleSaveStudent() {
        if (viewModel.isValidStudent()) {
            viewModel.addStudent();
            System.out.println("Student Saved: " + viewModel.getFullName());

            // Optional: Show success message or feedback to Student
            showSuccessMessage("Student saved successfully!");
        }
    }

    /**
     * Handles the Clear Form button action.
     */
    @FXML
    private void handleClearForm() {
        viewModel.clearForm();
        studentListView.getSelectionModel().clearSelection();
        System.out.println("Form cleared");
    }

    /**
     * Handles the Delete Student button action.
     */
    @FXML
    private void handleDeleteStudent() {
        Student selectedStudent = studentListView.getSelectionModel().getSelectedItem();
        if (selectedStudent != null) {
            viewModel.removeStudent(selectedStudent);
            System.out.println("Student deleted: " + selectedStudent.getFullName());
            showSuccessMessage("Student deleted successfully!");
        }
    }

    /**
     * Handles editing a Student by populating the form with their data.
     */
    private void handleEditStudent(Student student) {
        if (student != null) {
            viewModel.studentToEditProperty().set(student);
            viewModel.setFirstName(student.getFirstName());
            viewModel.setLastName(student.getLastName());
            viewModel.setEmail(student.getEmail());
            viewModel.setBirthDate(student.getBirthDate());

            System.out.println("Editing Student: " + student.getFullName());
        }
    }

    /**
     * Shows a success message (in a real application, this might show a toast or
     * status bar message).
     */
    private void showSuccessMessage(String message) {
        // In a real application, you might show this in a status bar, toast, or dialog
        System.out.println("Success: " + message);
    }

    /**
     * Gets the ViewModel instance (useful for testing or external access).
     */
    public StudentViewModel getViewModel() {
        return viewModel;
    }

    /**
     * Sets a custom ViewModel (useful for testing or dependency injection).
     */
    public void setViewModel(StudentViewModel viewModel) {
        this.viewModel = viewModel;
    }
}