package com.example.Student_LMS.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Student_LMS.Model_layer.Student_Model;
import com.example.Student_LMS.Service_Layer.Student_Service;

@RestController
@RequestMapping("/student")
@CrossOrigin(origins = "*")
public class Student_Controller {



    @Autowired
    Student_Service studentService;



   @GetMapping("/all-students")
    public List<Student_Model> viewstudents(){
        return studentService.getallstudnet();
    }



    public String addstudent(@RequestBody Student_Model student_Model){
        
        boolean added=studentService.addstudent(student_Model);

        if (added) {
            
            return "Successfully added";
        }

        return "Failed to add";

    }
    
}
