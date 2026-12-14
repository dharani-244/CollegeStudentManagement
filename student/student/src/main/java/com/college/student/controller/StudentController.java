package com.college.student.controller;
import com.college.student.model.Student;

import java.util.ArrayList;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping ("/api/students")
public class StudentController {
    ArrayList<Student> students=new ArrayList<>();

    public StudentController(){
        students.add(new Student(101,"dharani",20,"female","cse","dharni@gmail.com",90) );
        students.add(new Student(102, "sree", 19, "female", "cse", "sree@12", 60));
    }
    @GetMapping 
    public ArrayList<Student> getallStudents(){
        return students;
    }
    @GetMapping ("/{id}")
    public ArrayList<Student> getByID(@PathVariable int id){
        ArrayList<Student> res=new ArrayList<>();
        for(Student s:students){
            if(s.getStudentid()==id){
                res.add(s);
            }
        }
        return res;
    }
    @GetMapping ("/department")
    public ArrayList<Student> getDepartment(@RequestParam String name){
        ArrayList<Student> res=new ArrayList<>();
        for(Student s:students){
            if(s.getDepartment().equalsIgnoreCase(name)){
                res.add(s);
            }
        }
        return res;
        
    }
    @GetMapping ("/search")
    public ArrayList<Student> searchByname(@RequestParam String name){
        ArrayList<Student> res=new ArrayList<>();
        for(Student s:students){
            if(s.getStudentName().equalsIgnoreCase(name)){
                res.add(s);
            }
        }
        return res;
    }
    @GetMapping ("/filter")
   public ArrayList<Student> filterByMarks(@RequestParam double Marks){
        ArrayList<Student> res=new ArrayList<>();
            for(Student s:students){
                if(s.getMarks() > Marks){
                res.add(s);
            }
        }
        return res;
    }
    @PostMapping 
    public ArrayList<Student> addStudents(@PathVariable int id){
        ArrayList<Student> res=new ArrayList<>();
        for(Student s:students){
            if(s.getStudentid()!=id){
               res.add(s);
            }
        }
        return res;
    }
    
}
