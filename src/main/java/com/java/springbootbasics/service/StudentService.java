package com.java.springbootbasics.service;

import com.java.springbootbasics.dto.StudentDto;
import com.java.springbootbasics.entity.Student;
import com.java.springbootbasics.repository.StudentRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    public List<StudentDto> getAllStudent() {
        List<Student> studentList = studentRepository.findAll();
//        typecast Student to StudentDto and return list of studentDto using stream api
        return studentList.stream()
                .map(student -> modelMapper.map(student, StudentDto.class))
                .collect(Collectors.toList());
    }

    public StudentDto getStudentById(Long id) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found with " + id + " ID"));
//        convert student class into StudentDto class
        return modelMapper.map(student, StudentDto.class);
    }

    public StudentDto createNewStudent(StudentDto addStudentRequestDto) {
        Student newStudent = modelMapper.map(addStudentRequestDto, Student.class);
        Student student = studentRepository.save(newStudent);
        return modelMapper.map(student, StudentDto.class);
    }

    public void deleteStudentById(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new IllegalArgumentException("Student does not exists by id: " + id);
        }
        studentRepository.deleteById(id);
    }

    public StudentDto updateStudent(Long id, StudentDto studentDto) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found with ID: " + id));
//        this modelMapper update current student object with addStudentRequestDto object
        modelMapper.map(studentDto, student);
//        now new value updated in student object
//        now repository will save it
        student = studentRepository.save(student);
        return modelMapper.map(student, StudentDto.class);
    }

    public StudentDto updatePartialStudent(Long id, Map<String, Object> updates) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found with ID: " + id));
        updates.forEach((field, value) -> {
            switch (field) {
                case "name":
                    student.setName((String) value);
                    break;
                case "email":
                    student.setEmail((String) value);
                    break;
                default:
                    throw new IllegalArgumentException("Filed is not Supported");
            }
        });
        Student student1 = studentRepository.save(student);
        return modelMapper.map(student1, StudentDto.class);
    }

    public Page<StudentDto> getStudentByPageAndSize(int size, int page) {
        Pageable pageable = PageRequest.of(size, page);
        Page<Student> studentPage = studentRepository.findAll(pageable);
        return studentPage.map(student -> modelMapper.map(student, StudentDto.class));
    }

}
