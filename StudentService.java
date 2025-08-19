package com.example.demo.service;

import com.example.demo.DTO.StudentSaveDto;
import com.example.demo.entity.Student;
import com.example.demo.enums.Role;
import com.example.demo.repository.StudentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository sr;

    @Autowired
    private PasswordEncoder passwordEncoder;
    
    public Student saveStudent(StudentSaveDto ssd) {
        Student s = new Student();
        s.setName(ssd.getName());
        s.setEmail(ssd.getEmail());
        s.setPassword(passwordEncoder.encode(ssd.getPassword()));
        s.setPhone(ssd.getPhone());
        s.setRollNumber(ssd.getRollNumber());
        s.setCourse(ssd.getCourse());
        s.setDepartment(ssd.getDepartment());
        s.setRole(ssd.getRole()); 
        return sr.save(s);
    }

    public List<Student> findAllStudent() {
        return sr.findAll();
    }

    public Optional<Student> findStuById(Integer id) {
        return sr.findById(id);
    }

    public Optional<Student> findByRollNumber(int rollNumber) {
        return sr.findByRollNumber(rollNumber);
    }

    public List<Student> searchByName(String name) {
        return sr.findByNameContainingIgnoreCase(name);
    }

    public boolean deleteById(Integer id) {
        if (sr.existsById(id)) {
            sr.deleteById(id);
            return true;
        }
        return false;
    }

    public Student updateStudent(Integer id, String name, String email, String password, Long phone,
                                  int rollNumber, String course, String department, Role role) {
        Optional<Student> optionalStudent = sr.findById(id);
        if (optionalStudent.isPresent()) {
            Student s = optionalStudent.get();
            s.setName(name);
            s.setEmail(email);
            s.setPassword(passwordEncoder.encode(password));
            s.setPhone(phone);
            s.setRollNumber(rollNumber);
            s.setCourse(course);
            s.setDepartment(department);
            s.setRole(role);
            return sr.save(s);
        }
        return null;
    }
}
