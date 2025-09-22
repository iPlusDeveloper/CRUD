package com.iplus.studentManagement.service.serviceInterface;

import com.iplus.studentManagement.dto.StudentDto;

import java.util.List;

public interface StudentServiceInterface {

    StudentDto createStudent(StudentDto dto);
    List<StudentDto> getAllStudents();
    StudentDto getStudentById(Long id);
    StudentDto updateStudent(Long id, StudentDto dto);
    void deleteStudent(Long id);
}
