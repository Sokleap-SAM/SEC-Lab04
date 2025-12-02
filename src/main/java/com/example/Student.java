package com.example;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // Generates getters for all fields, setters for all non-final fields,
      // toString, equals, and hashCode methods.
@NoArgsConstructor // Generates a constructor with no arguments.
@AllArgsConstructor // Generates a constructor with arguments for all fields.
// @ToString is now redundant because @Data includes it, but you might use it
// if you needed to exclude fields. For this example, we'll keep @Data.
public class Student {
    private String firstName;
    private String lastName;
    private String email;
    private LocalDate birthDate;

    public String getFullName() {
        return firstName + " " + lastName;
    }

    @Override
    public String toString() {
        return getFullName() + " (email: " + getEmail() + ", BoD:" + (birthDate != null ? birthDate.toString() : "N/A") + ")"; 
    }
}