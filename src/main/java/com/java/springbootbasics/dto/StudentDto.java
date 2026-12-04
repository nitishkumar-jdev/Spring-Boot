package com.java.springbootbasics.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class StudentDto {

    private Long id;

    @NotBlank(message = "Student name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Please provide a valid email address")
    @Size(max = 150, message = "Email cannot exceed 150 characters")
    private String email;

    @Pattern(regexp = "^[0-9]{10,15}$",
            message = "Phone number must contain 10 to 15 digits")
    private String phoneNumber;

    @Past(message = "Date of birth must be in the past")
    private LocalDate dateOfBirth;

    @Size(max = 100, message = "Course cannot exceed 100 characters")
    private String course;

    @Min(value = 16, message = "Age must be at least 16")
    @Max(value = 100, message = "Age cannot exceed 100")
    private Integer age;

    @Pattern(regexp = "^(Male|Female|Other)$",
            message = "Gender must be Male, Female, or Other")
    private String gender;

    @Size(max = 255, message = "Address cannot exceed 255 characters")
    private String address;

    @PastOrPresent(message = "Admission date cannot be in the future")
    private LocalDate admissionDate;

    private Boolean active;

    @Override
    public String toString() {
        return "StudentDto{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", dateOfBirth=" + dateOfBirth +
                ", course='" + course + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                ", address='" + address + '\'' +
                ", admissionDate=" + admissionDate +
                ", active=" + active +
                '}'+"\n";
    }
}
