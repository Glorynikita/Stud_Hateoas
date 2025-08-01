package com.example.HateoasDemo.controller;

import com.example.HateoasDemo.assembler.StudResourceAssembler;
import com.example.HateoasDemo.model.StudentEntity;
import com.example.HateoasDemo.service.StudentService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private StudResourceAssembler assembler;



//    @GetMapping
//    public List<StudentEntity> getStudents() {
//        return studentService.getStudents();
//    }

    @GetMapping("{id}")
    public StudentEntity getStudentById(@PathVariable Long id) {
        return studentService.getStudentsById(id);
    }

    @PostMapping("/add")
    public StudentEntity addStudent(@RequestBody StudentEntity studentEntity) {
        return studentService.addStudents(studentEntity);
    }

//    @GetMapping
//    public PagedModel<EntityModel<StudentEntity>> getStudents(
//            @RequestParam (defaultValue = "0") int page,
//            @RequestParam (defaultValue = "5") int size,
//            PagedResourcesAssembler<StudentEntity> assembler )
//    {
//        return studentService.getStudents(page,size);
//
//    }

    @GetMapping
    public PagedModel<EntityModel<StudentEntity>> getStudents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            PagedResourcesAssembler<StudentEntity> pagedAssembler // Injected here
    ) {
        Page<StudentEntity> studentPage = studentService.getStudents(page, size);
        return pagedAssembler.toModel(studentPage, assembler);
    }


    @DeleteMapping
    public void deleteStudentById(@RequestParam Long id) {
        studentService.deleteStudById(id);
   }
}
