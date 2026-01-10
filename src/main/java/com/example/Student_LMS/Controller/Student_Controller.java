package com.example.Student_LMS.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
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

      @GetMapping("/student-id/{sid}")
    public Student_Model getstudnetbyid(@PathVariable int sid){
        return studentService.search_student_by_id(sid);
    }


@PostMapping("/add")
    public String addstudent(@RequestBody Student_Model student_Model){
        
        boolean added=studentService.addstudent(student_Model);

        if (added) {
            
            return "Successfully added";
        }

        return "Failed to add or student with id already exists";

    }
    


@PatchMapping("/update/{sid}")
    public String pratialupdate(@PathVariable int sid,@RequestBody Student_Model student_Model){

    boolean updated=studentService.update_particular_studnet_data(sid, student_Model);
    if (updated) {
        return "Updated successfully";
    }
    return "Failed to update";
}

@DeleteMapping("/delete/{sid}")
public String delete(@PathVariable int sid){
    boolean deleted=studentService.delete_studnet_by_id(sid);
    if (deleted) {
        return "deleted successfully";
    }
    return "failed to delete";
}




}
