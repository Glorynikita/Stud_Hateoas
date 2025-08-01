package com.example.HateoasDemo.assembler;

import com.example.HateoasDemo.controller.StudentController;
import com.example.HateoasDemo.model.StudentEntity;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class StudResourceAssembler implements RepresentationModelAssembler<StudentEntity, EntityModel<StudentEntity>> {
    @Override
    public EntityModel<StudentEntity> toModel(StudentEntity studentEntity){
        return EntityModel.of(studentEntity,
                linkTo(methodOn(StudentController.class).getStudentById(studentEntity.getId())).withSelfRel(),
                linkTo(StudentController.class).withRel("all-students")
         );
    }
}
