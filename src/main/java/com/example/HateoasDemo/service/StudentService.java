package com.example.HateoasDemo.service;

import com.example.HateoasDemo.assembler.StudResourceAssembler;
import com.example.HateoasDemo.model.StudentEntity;
import com.example.HateoasDemo.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepo studentRepo;

//    @Autowired
//    private PagedResourcesAssembler<StudentEntity> pagedAssembler;

    @Autowired
    private StudResourceAssembler assembler;

//    public List<StudentEntity> getStudents() {
//        return studentRepo.findAll();
//    }

    public StudentEntity getStudentsById(Long id) {
        return studentRepo.findById(id)
                .orElseThrow(()->new RuntimeException("Student not found"));
    }

    public StudentEntity addStudents(StudentEntity studentEntity) {
        return studentRepo.save(studentEntity);
    }

//    public PagedModel<EntityModel<StudentEntity>> getStudents(int page, int size) {
//        Pageable pageable = PageRequest.of(page, size);
//        Page<StudentEntity> students = studentRepo.findAll(pageable);
//        return pagedAssembler.toModel(students, assembler);
//    }

    public Page<StudentEntity> getStudents(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return studentRepo.findAll(pageable);
    }


    public void deleteStudById(Long id) {
        studentRepo.deleteById(id);
    }
}
