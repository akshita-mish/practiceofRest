package com.example.practiceofRest;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import static javax.swing.UIManager.put;

@RestController
@RequestMapping("/student")
public class StudentController {
    Map<Long ,Student> map= new HashMap<>();
    @GetMapping
    public ArrayList<Student> getAll(){
        return new ArrayList<>(map.values());
    }
    @PostMapping
    public String createStudent(@RequestBody Student stu){
        map.put(( long) stu.getRoll_no(),stu);
        return "data set successfully";

    }
    //for getting any studnets data
    @GetMapping("/{roll}")
    public Student getdata(@PathVariable long roll){
        return map.get(roll);
    }
    //delete data
    @DeleteMapping("/{roll}")
    public String deleteData(@PathVariable long roll){
        map.remove(roll);
        return " delted succesfully";
    }
    //updating data
    @PutMapping("/{roll}")
    public String updateStudent(@PathVariable long roll,@RequestBody Student stu){
        map.put(roll,stu);
        return "updated successfully";
    }
}
