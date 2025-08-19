package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.StudentSaveDto;
import com.example.demo.DTO.StudentUpdateDto;
import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService ss;

    @PostMapping
    public ResponseEntity<Student> saveStudent(@RequestBody StudentSaveDto ssd) {
        Student savedStudent = ss.saveStudent(ssd);
        savedStudent.setPassword(null); // Hide password in response
        return ResponseEntity.ok(savedStudent);
    }

    @GetMapping
    public ResponseEntity<List<Student>> findAll() {
        List<Student> list = ss.findAllStudent();
        return list.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> findById(@PathVariable Integer id) {
        return ss.findStuById(id)
                .map(student -> {
                    student.setPassword(null);
                    return ResponseEntity.ok(student);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/roll/{rollNumber}")
    public ResponseEntity<Student> findByRoll(@PathVariable int rollNumber) {
        return ss.findByRollNumber(rollNumber)
                .map(student -> {
                    student.setPassword(null);
                    return ResponseEntity.ok(student);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search/{name}")
    public ResponseEntity<List<Student>> searchByName(@PathVariable String name) {
        List<Student> result = ss.searchByName(name);
        return result.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(result);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        return ss.deleteById(id) ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<Student> update(@PathVariable Integer id, @RequestBody StudentUpdateDto sud) {
        Student updated = ss.updateStudent(
                id,
                sud.getName(),
                sud.getEmail(),
                sud.getPassword(),
                sud.getPhone(),
                sud.getRollNumber(),
                sud.getCourse(),
                sud.getDepartment(),
                sud.getRole()
        );
        if (updated != null) {
            updated.setPassword(null); // to hide password
            return ResponseEntity.ok(updated);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
