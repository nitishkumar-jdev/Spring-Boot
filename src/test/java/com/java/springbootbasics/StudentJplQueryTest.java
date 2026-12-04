package com.java.springbootbasics;

import com.java.springbootbasics.dto.StudentDto;
import com.java.springbootbasics.entity.Student;
import com.java.springbootbasics.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.stream.Collectors;

@SpringBootTest
public class StudentJplQueryTest {

    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private ModelMapper modelMapper;

    @Test
    public void testPatientRepository() {

        List<Student> studentList = studentRepository.findAll();
        List<StudentDto> studentDtoList = studentList.stream()
                .map(student -> modelMapper.map(student, StudentDto.class))
                .collect(Collectors.toList());
        System.out.println(studentDtoList);

//        Patient patient = patientRepository.findByName("Amit Sharma");
//        System.out.println(patient);

//        This query find patient either birthDate or email
//        List<Patient> patientList = patientRepository.findByBirthDateOrEmail(LocalDate.of(2000, 5, 15),"amit@gmail.com");
//        List<Patient> patientList = patientRepository.findByNameContainingOrderByIdDesc("ra");

//        List<Patient> patientList = patientRepository.findByBloodGroup(BloodGroupType.A_POSITIVE);

//        List<Patient> patientList = patientRepository.findByBornAfterDate(LocalDate.of(2000, 10,10));
//

//        for (Patient patient2 : patientList) {
//            System.out.println(patient2);
//        }

//        List<Object[]> bloodGroupList = patientRepository.countEachBloodGroupType();
//        for (Object[] obj : bloodGroupList) {
//            System.out.println(obj[0] + " " + obj[1]);
//        }

//        List<Patient> patientList= patientRepository.findAllPatient();
//        System.out.println(patientList);

//        int affectedRow= patientRepository.updateNameWithId("Rahul Singh", 24L);
//        System.out.println(affectedRow);

//        Projection in JPQL
//        List<BloodGroupCountResponseEntity> countEachBloodGroup= patientRepository.countEachBloodGroup();
//        for(BloodGroupCountResponseEntity b: countEachBloodGroup){
//            System.out.println(b.toString());
//        }

//        Pagination

//        Page<Patient> patientPage= patientRepository.findAll(PageRequest.of(1,2, Sort.by("name")));
//        for(Patient patient:patientPage){
//            System.out.println(patient);
//        }

        //
//        List<Patient> patientList= patientRepository.findAllPatientWithAppointment();
//        System.out.println(patientList);

    }

}


