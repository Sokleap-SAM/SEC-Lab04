# JavaFX MVVM Example

This project demonstrates the **Model-View-ViewModel (MVVM)** design pattern implementation using JavaFX. It showcases how to create a data-driven Student interface with proper separation of concerns between the presentation layer and business logic.

## 🎯 Project Overview

The application implements a simple Student management system where you can:
- Add Students with first and last names
- View all Students in a list
- Delete selected Students
- Edit existing Students (double-click to edit)
- Real-time display of full name as you type

## 🏗️ MVVM Architecture

### Components

1. **Model** (`Student.java`)
   - Represents the Student data entity
   - Contains business logic for Student operations
   - Independent of UI concerns

2. **View** (`Student_view.fxml`)
   - Defines the Student interface using FXML
   - Contains UI elements and layout
   - Declaratively binds to ViewModel properties

3. **ViewModel** (`StudentViewModel.java`)
   - Exposes properties for data binding
   - Manages presentation logic
   - Bridges the gap between Model and View

4. **Controller** (`StudentController.java`)
   - Handles the interaction between View and ViewModel
   - Sets up data binding and event handlers
   - Implements the Controller part of MVVM

### Key MVVM Features Demonstrated

- **Data Binding**: Two-way binding between UI controls and ViewModel properties
- **Property Change Notification**: Automatic UI updates when data changes
- **Computed Properties**: Full name automatically updates when first/last name changes
- **Command Pattern**: Button actions handled through ViewModel methods
- **Observable Collections**: ListView automatically reflects changes in Student list
- **Form Validation**: Save button enabled/disabled based on form validity

## 🚀 Getting Started

### Prerequisites

- Java 11 or higher
- Maven 3.6+
- JavaFX 17+ (included via Maven dependencies)

### Building the Project

1. **Clone or navigate to the project directory:**
   ```bash
   cd MvvmJavaFXExample
   ```

2. **Compile the project:**
   ```bash
   mvn clean compile
   ```

3. **Run the application:**
   ```bash
   mvn javafx:run
   ```

   Alternative method:
   ```bash
   mvn exec:java -Dexec.mainClass="com.example.Main"
   ```

### Building a JAR

To create a standalone JAR file:

```bash
mvn clean package
```

This creates a fat JAR in the `target/` directory that includes all dependencies.

## 📋 How to Use

1. **Adding Students:**
   - Enter first and last name in the text fields
   - Watch the full name update automatically
   - Click "Save Student" to add to the list
   - The form clears automatically after saving

2. **Managing Students:**
   - View all Students in the list below the form
   - Select a Student and click "Delete Selected" to remove
   - Double-click any Student in the list to edit them
   - Use "Clear Form" to reset the input fields

3. **Real-time Features:**
   - Full name updates as you type
   - Save button is disabled when form is invalid
   - Delete button is disabled when no Student is selected
   - Student count updates automatically

## 🔧 Project Structure

```
MvvmJavaFXExample/
├── pom.xml                              # Maven configuration
├── README.md                            # This file
└── src/
    └── main/
        ├── java/com/example/
        │   ├── Main.java                # Application entry point
        │   ├── Student.java                # Model class
        │   ├── StudentViewModel.java       # ViewModel class
        │   └── StudentController.java      # Controller class
        └── resources/
            └── Student_view.fxml           # FXML View definition
```

## 💡 MVVM Benefits Demonstrated

1. **Separation of Concerns:**
   - UI logic separated from business logic
   - Each component has a single responsibility
   - Easy to modify one layer without affecting others

2. **Testability:**
   - ViewModel can be unit tested without UI
   - Business logic isolated from presentation
   - Mock dependencies easily

3. **Data Binding:**
   - Automatic synchronization between UI and data
   - Reduced boilerplate code
   - Declarative UI updates

4. **Maintainability:**
   - Clear code organization
   - Loose coupling between components
   - Easy to extend and modify

## 🧪 Testing

The project includes test dependencies for:
- **JUnit 5**: Unit testing framework
- **TestFX**: JavaFX UI testing framework

To run tests:
```bash
mvn test
```

## 🔧 Development Tips

### Adding New Features

1. **New Model Properties:**
   - Add properties to `Student.java`
   - Update `StudentViewModel.java` to expose new properties
   - Modify `Student_view.fxml` to include new UI elements
   - Update `StudentController.java` for data binding

2. **New Commands:**
   - Add methods to `StudentViewModel.java`
   - Create corresponding handlers in `StudentController.java`
   - Add buttons or menu items in `Student_view.fxml`

### Data Binding Best Practices

- Use `StringProperty`, `IntegerProperty`, etc. for bindable properties
- Implement bidirectional binding for input controls
- Use `ObservableList` for collections
- Leverage `Bindings.createStringBinding()` for computed properties

### Common Issues

1. **FXML Loading Errors:**
   - Ensure FXML file is in `src/main/resources`
   - Check that `fx:controller` attribute matches your controller class
   - Verify all `fx:id` attributes have corresponding `@FXML` fields

2. **Data Binding Not Working:**
   - Ensure properties are of correct JavaFX property types
   - Check bidirectional vs unidirectional binding usage
   - Verify property change notifications are working

## 📚 Learning Resources

- [JavaFX Documentation](https://openjfx.io/javadoc/17/)
- [MVVM Pattern Overview](https://docs.microsoft.com/en-us/xamarin/xamarin-forms/enterprise-application-patterns/mvvm)
- [JavaFX Data Binding Tutorial](https://docs.oracle.com/javafx/2/binding/jfxpub-binding.htm)

## 🤝 Contributing

Feel free to submit issues, fork the repository, and create pull requests for any improvements.

## 📄 License

This project is created for educational purposes and is part of the International Software Engineering Concepts course materials.

---

**Note:** This example demonstrates core MVVM concepts in JavaFX. In production applications, you might want to add features like dependency injection, navigation management, validation frameworks, and more sophisticated state management.