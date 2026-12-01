package com.example.demo.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.Student;

@RestController
@RequestMapping("/api")
public class StudentController {

	@GetMapping("/students")
	public String getAllStudents() {
		return "Displaying all students";
	}

	@GetMapping("/students/{id}")
	public String id(@PathVariable int id) {
		return "Displaying student with ID: " + id;
	}

	@GetMapping("/students/department")
	public String dept(@RequestParam String dept) {
		return "Displaying students from department: " + dept;
	}

	@GetMapping("/students/search")
	public String search(@RequestParam String name) {
		return "Searching student: " + name;
	}

	@GetMapping("/students/filter")
	public String filter(@RequestParam double minMarks) {
		return "Displaying students with marks above " + minMarks;
	}

    @PostMapping("/students")
    public String add(@RequestBody Student student) {
	    return "Student added successfully";
    }

    @PutMapping("/students/{id}")
    public String update(@PathVariable int id,@RequestBody Student student) {
	    return "Student updated successfully";
    }

    @DeleteMapping("/students/{id}")
    public String delete(@PathVariable int id) {
	    return "Student deleted successfully";
    }

    /* 
    @GetMapping("/student/count")
    public String count() {
	    return "Total Students: 10";
    }

    @GetMapping("/student/topstudents")
    public String topStud() {
	    return "Displaying students with marks above 90";
    }

    @GetMapping("/student/searchdetails")
    public String searchDetails(@RequestParam String department,@RequestParam String gender) {
	    return "Department: "+department+", Gender: "+gender;
    }

    @PostMapping("/student/checkid")
    public String checkId(@RequestParam int id) {
	    return "Student ID already exists";
    }

    @GetMapping("/student/find/{id}")
    public String findStudent(@PathVariable int id) {
	    return "Student not found";
    }

    @GetMapping("/student/highestmarks")
    public String highestMarks() {
	    return "Student with highest marks:Rahul-->98.5";
    }

    @GetMapping("/student/average")
    public String averageMarks() {
	    return "Average Marks: 82.5";
    }
*/

}
