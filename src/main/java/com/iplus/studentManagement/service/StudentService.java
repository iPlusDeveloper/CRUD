package com.iplus.studentManagement.service;

import com.iplus.studentManagement.dto.StudentDto;
import com.iplus.studentManagement.entity.Student;
import com.iplus.studentManagement.repository.StudentRepository;
import com.iplus.studentManagement.service.serviceInterface.StudentServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentService implements StudentServiceInterface {

    @Autowired
    private StudentRepository studentRepository;

    public StudentDto createStudent(StudentDto dto) {
        Student student = new Student();
        student.setName(dto.getName());
        student.setAge(dto.getAge());
        student.setDepartment(dto.getDepartment());
        student.setMarks(dto.getMarks());
        Student saved = studentRepository.save(student);
        return new StudentDto(saved.getId(), saved.getName(), saved.getAge(), saved.getDepartment(), saved.getMarks());
    }

    public List<StudentDto> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(s -> new StudentDto(
                        s.getId(),
                        s.getName(),
                        s.getAge(),
                        s.getDepartment(),
                        s.getMarks()
                ))
                .collect(Collectors.toList());
    }

    public StudentDto getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
        return new StudentDto(student.getId(), student.getName(), student.getAge(), student.getDepartment(), student.getMarks());
    }

    public StudentDto updateStudent(Long id, StudentDto dto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
        student.setName(dto.getName());
        student.setAge(dto.getAge());
        student.setDepartment(dto.getDepartment());
        student.setMarks(dto.getMarks());
        Student updated = studentRepository.save(student);
        return new StudentDto(updated.getId(), updated.getName(), updated.getAge(), updated.getDepartment(), updated.getMarks());
    }

    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new RuntimeException("Student not found with id: " + id);
        }
        studentRepository.deleteById(id);
    }


}
