package com.student.studentmgmt.service;

import org.springframework.stereotype.Service;

import com.student.studentmgmt.model.Student;
import com.student.studentmgmt.repository.StudentRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import java.util.List;
import java.util.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class StudentService {
    private final StudentRepository repository;

   
    public Student create(Student s){
         s.ensureId();
        log.info("Creating student {}", s.getId());
        return repository.save(s);
    }
     
    public Student get(String id){
        return repository.findById(id).orElse(null);
    }

    public List<Student> getAll(){
        return repository.findAll();
    }

    public Student  update(String id,Student updated){
        Student existingId = get(id);

        if (existingId == null) return null;
       
        return repository.findById(id)
        .map(existing -> {
            existing.setName(updated.getName());
            existing.setAge(updated.getAge());
             return repository.save(existing);
        })
         .orElseThrow(() -> new RuntimeException("Student not found: " + id));
       // existingId.setName(updated.getName());
       // existingId.setAge(updated.getAge());

       // return repository.save(existingId);
    }

     public boolean delete(String id) {
        repository.deleteById(id);
        return true;
    }

}
