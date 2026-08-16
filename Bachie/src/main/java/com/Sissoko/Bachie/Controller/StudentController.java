package com.Sissoko.Bachie.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @GetMapping
    public String getStudents(){

        return "All Students";
    }
    @PostMapping("post")
    public String createStudent(@RequestBody Student student){
        return "Students created" + student;
    }
    //a post method for the record object
    @PostMapping("/student-record")
    public String createStudentRecord(@RequestBody StudentRecord studentRecord){
        return "Students created" + studentRecord;
    }
    //using the path variable to get the specific name as path of the URL
    @GetMapping("{name}")
    public String getStudentName(
            @PathVariable("name")String name
    ) {

        return "The name of the student: " + name;
    }
    //using request parameter to request a the id and the name
    @GetMapping("/search")
    public String searchByNameAndId(
            @RequestParam String name,
            @RequestParam int id
    ){
        return " Searching for name :"+ name + " with an ID of: " +id;
    }
    @PutMapping ("update/{id}")
    public  String updateStudent(
            @PathVariable("id") int id
    ){
        return "The Student with an id of: "+ id + " has been updated";
    }
    // a method that delete by name
    @DeleteMapping("delete/{name}")
    public String deleteStudentByName(@PathVariable("name") String name){
        return "Student named: "+ name + " has been Successfully deleted";
    }


}
