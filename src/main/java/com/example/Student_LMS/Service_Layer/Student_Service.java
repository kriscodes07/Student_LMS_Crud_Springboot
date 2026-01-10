package com.example.Student_LMS.Service_Layer;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


import org.springframework.stereotype.Service;

import com.example.Student_LMS.Model_layer.Student_Model;

import jakarta.annotation.PostConstruct;

@Service
public class Student_Service {
 private List<Student_Model> studeents=new ArrayList<>();



@PostConstruct
    public void init(){

        studeents.add(new Student_Model(101, "krisna", "BCA AIML", 9.1));
        studeents.add(new Student_Model(102, "Pragyan", "BCA DS", 7.4));
        studeents.add(new Student_Model(103, "Aditya", "BCA General", 8.4));
        studeents.add(new Student_Model(104, "Deepak ", "BCA Cybersecurity", 6.1));
        studeents.add(new Student_Model(105, "Ansu", "BCA", 6.1));
        studeents.add(new Student_Model(106, "Raj", "BCA", 4.1));
         studeents.add(new Student_Model(101, "krisna", "BCA AIML", 9.1));
        studeents.add(new Student_Model(102, "Pragyan", "BCA DS", 7.4));
        studeents.add(new Student_Model(103, "Aditya", "BCA General", 8.4));
        studeents.add(new Student_Model(104, "Deepak ", "BCA Cybersecurity", 6.1));
        studeents.add(new Student_Model(105, "Ansu", "BCA", 6.1));
        studeents.add(new Student_Model(106, "Raj", "BCA", 4.1));

    }



public List<Student_Model> getallstudnet(){
        return studeents;
    }
public boolean delete_studnet_by_id(int sid){


       Iterator<Student_Model>studIterator=studeents.iterator();

       while (studIterator.hasNext()) {
        Student_Model student_Model=studIterator.next();
        if (student_Model.getStudetnt_id()==sid) {
            studIterator.remove();
            return true;
            
        }
        
       }
       return false;


    }
public Student_Model search_student_by_id(int sid){
        for (Student_Model student_Model : studeents) {
            if (student_Model.getStudetnt_id()==sid) {
                return student_Model;

                
            }
        }
        return null;
    }
public boolean update_particular_studnet_data(int sid,Student_Model student_Models){

    for (Student_Model student_Model : studeents) {
        
        if (student_Model.getStudetnt_id()==sid) {

            if(student_Models.getStudent_name()!=null){
                student_Model.setStudent_name(student_Models.getStudent_name());
                  return true;
            }
            if(student_Models.getCGPA()!=null){
                student_Model.setCGPA(student_Models.getCGPA());
                 return true; 
            }
            if(student_Models.getStudent_course()!=null){
                student_Model.setStudent_course(student_Models.getStudent_course());
                 return true;  
            }
          
           
        }
       
    }
     return false;

    
}
public Boolean addstudent(Student_Model student_Modelss) {
for (Student_Model student_Model : studeents) {

    if (student_Model.getStudetnt_id()==student_Modelss.getStudetnt_id()) {
        return false;
        
    }
    
}
 studeents.add(student_Modelss);
    return true;
    
    
}






}
