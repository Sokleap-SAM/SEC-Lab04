package com.example;

import java.time.LocalDate;
import java.util.Comparator;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;

/**
 * StudentViewModel class that acts as the ViewModel in the MVVM pattern.
 * This class exposes properties that the View can bind to and handles
 * the presentation logic.
 */
public class StudentViewModel {
    private final StringProperty firstName = new SimpleStringProperty("");
    private final StringProperty lastName = new SimpleStringProperty("");
    private final StringProperty email = new SimpleStringProperty("");
    private final ObjectProperty<LocalDate> birthDate = new SimpleObjectProperty<>(null);
    private final ObservableList<Student> students = FXCollections.observableArrayList();
    private final SortedList<Student> sortedStudents;
    private final FilteredList<Student> filteredStudents;
    private final ObjectProperty<Student> studentToEdit = new SimpleObjectProperty<>(null);
    private final ObjectProperty<Comparator<Student>> currentComparator = new SimpleObjectProperty<>(
            Comparator.comparing(Student::getLastName));
    private final BooleanProperty ascending = new SimpleBooleanProperty(true);
    private final StringProperty searchQuery = new SimpleStringProperty("");

    public StudentViewModel() {
        this.filteredStudents = new FilteredList<>(students, p -> true);
        this.sortedStudents = new SortedList<>(filteredStudents);
        this.sortedStudents.comparatorProperty().bind(currentComparator);
        setupSearchListener();
        initialStudents();
    }

    private void setupSearchListener() {
        searchQuery.addListener((obs, oldVal, newVal) -> {
            filteredStudents.setPredicate(student -> {
                if (newVal == null || newVal.isEmpty()) {
                    return true;
                }
                
                String lowerCaseFilter = newVal.toLowerCase();

                if (student.getFirstName().toLowerCase().contains(lowerCaseFilter)) {
                    return true; 
                } else if (student.getLastName().toLowerCase().contains(lowerCaseFilter)) {
                    return true; 
                } else if (student.getEmail().toLowerCase().contains(lowerCaseFilter)) {
                    return true; 
                }
                
                if (student.getBirthDate() != null) {
                    if (student.getBirthDate().toString().contains(lowerCaseFilter)) {
                        return true;
                    }
                }
                
                return false; 
            });
        });
    }

    private void initialStudents() {
        students.add(new Student("HONGNYHENG", "CHIN", "nyheng111@gmail.com", LocalDate.of(2005, 12, 29)));
        students.add(new Student("DAVIN", "DO", "do.davin@gmail.com", LocalDate.of(2005, 2, 13)));
        students.add(new Student("SOKLEAP", "SAM", "leap@gmail.com", LocalDate.of(2005, 6, 21)));
        students.add(new Student("SETHASARAKVATH", "THY", "vath123@yahoo.com", LocalDate.of(2006, 1, 2)));
        students.add(new Student("NAIEANG", "SRUN", "naieang@etu.itc.edu.kh", LocalDate.of(2005, 11, 16)));
        students.add(new Student("RITH", "VIRAK", "rith123@hotmail.com", LocalDate.of(2003, 12, 24)));
        students.add(new Student("PANHARITH", "CHEA", "rithrith@yahoo.com", LocalDate.of(2005, 9, 4)));
        students.add(new Student("MUNNY RATANAK", "NOCH", "nak123@gmail.com", LocalDate.of(2005, 3, 24)));
        students.add(new Student("CHANSEREYVONG", "TAT", "vong1111@gmail.com", LocalDate.of(2005, 6, 20)));
        students.add(new Student("SITHA", "HUOTH", "sitha111@etu.itc.edu.kh", LocalDate.of(2005, 12, 31)));
        students.add(new Student("ANN", "KHEANG", "ann67@etu.itc.edu.kh", LocalDate.of(2004, 4, 18)));
        students.add(new Student("SOPHAPHIRUM", "NUT", "phirum99@yahoo.com", LocalDate.of(2004, 2, 2)));
        students.add(new Student("KHEMCHHUN", "TRY", "chhun@etu.itc.edu.kh", LocalDate.of(2006, 3, 25)));
        students.add(new Student("PULPRACHGNAR", "PON", "prachgnar@etu.itc.edu.kh", LocalDate.of(2005, 9, 8)));
    }

    public StringProperty searchQueryProperty(){
        return searchQuery;
    }

    public ObjectProperty<Student> studentToEditProperty() {
        return studentToEdit;
    }

    public ObservableList<Student> getSortedStudents() {
        return sortedStudents;
    }

    public BooleanProperty ascendingProperty() {
        return ascending;
    }

    // Property accessors for data binding
    public StringProperty firstNameProperty() {
        return firstName;
    }

    public StringProperty lastNameProperty() {
        return lastName;
    }

    public StringProperty emailProperty() {
        return email;
    }

    public ObjectProperty<LocalDate> birthDateProperty() {
        return birthDate;
    }

    public ObservableList<Student> getStudents() {
        return students;
    }

    public boolean isAscending() {
        return ascending.get();
    }

    public String getFirstName() {
        return firstName.get();
    }

    public void setFirstName(String firstName) {
        this.firstName.set(firstName);
    }

    public String getLastName() {
        return lastName.get();
    }

    public void setLastName(String lastName) {
        this.lastName.set(lastName);
    }

    /**
     * Computed property that returns the full name by combining first and last
     * name.
     * This is called whenever the first or last name changes.
     */
    public String getFullName() {
        String first = firstName.get();
        String last = lastName.get();

        if (first == null)
            first = "";
        if (last == null)
            last = "";

        return (first + " " + last).trim();
    }

    public String getEmail() {
        return email.get();
    }

    public void setEmail(String email) {
        this.email.set(email);
    }

    public LocalDate getBirthDate() {
        return birthDate.get();
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate.set(birthDate);
    }

    /**
     * Adds a new Student to the collection based on current first and last name
     * values.
     */
    public void addStudent() {
        if (isValidStudent()) {
            Student newOrUpdatedStudent = new Student(getFirstName(), getLastName(), getEmail(), getBirthDate());

            Student oldStudent = studentToEdit.get();
            if (oldStudent != null) {
                students.remove(oldStudent);
                studentToEdit.set(null); // Clear tracker
            }
            students.add(newOrUpdatedStudent);
            clearForm();
        }
    }

    /**
     * Removes a Student from the collection.
     */
    public void removeStudent(Student student) {
        if (student != null) {
            students.remove(student);
        }
    }

    /**
     * Clears the form by resetting first and last name properties.
     */
    public void clearForm() {
        setFirstName("");
        setLastName("");
        setEmail("");
        setBirthDate(null);
        studentToEdit.set(null);
    }

    /**
     * Validates if the current first and last name form a valid Student.
     */
    public boolean isValidStudent() {
        String first = getFirstName();
        String last = getLastName();
        return first != null && !first.trim().isEmpty() &&
                last != null && !last.trim().isEmpty() && getBirthDate() != null;
    }

    /**
     * Gets the count of Students in the collection.
     */
    public int getStudentCount() {
        return students.size();
    }

    public void sortStudentsBy(String fieldName) {
        Comparator<Student> comparator;

        switch (fieldName) {
            case "First Name":
                comparator = Comparator.comparing(Student::getFirstName);
                break;
            case "Last Name":
                comparator = Comparator.comparing(Student::getLastName);
                break;
            case "Email":
                comparator = Comparator.comparing(Student::getEmail);
                break;
            case "Birth Date":
                // Handle nulls first, then sort by date (oldest first)
                comparator = Comparator.comparing(
                        Student::getBirthDate,
                        Comparator.nullsLast(Comparator.naturalOrder()));
                break;
            default:
                // Default to Last Name or existing comparator
                return;
        }

        if (!isAscending()) {
            comparator = comparator.reversed();
        }

        // Update the bound comparator property, which automatically re-sorts the
        // SortedList
        currentComparator.set(comparator);
    }
}