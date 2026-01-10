
package com.example.Student_LMS.Model_layer;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

import lombok.Setter;

@Data
@AllArgsConstructor
@Getter
@Setter
public class Student_Model {
    


    private Integer Studetnt_id;
    private String Student_name;
    private String Student_course;
    private Double CGPA;

    Student_Model(){

    }
}
