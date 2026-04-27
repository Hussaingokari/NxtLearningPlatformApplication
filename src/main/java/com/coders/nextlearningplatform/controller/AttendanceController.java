package com.coders.nextlearningplatform.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coders.nextlearningplatform.Entity.Attendance;
import com.coders.nextlearningplatform.Service.AttendanceService;
import com.coders.nextlearningplatform.responsedto.ApiResponse;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;
    
    // this i changes done
    @PostMapping("/checkin/{studentId}")
    public ResponseEntity<ApiResponse<Attendance>> checkIn(
            @PathVariable Long studentId) { Attendance attendance = attendanceService.checkIn(studentId);
            
        return new ResponseEntity<>(new ApiResponse<>("Check IN Success",attendance),HttpStatus.ACCEPTED);
    }


    // std  need to  check out
    @PostMapping("/checkout/{studentId}")
    public Attendance checkOut(@PathVariable Long studentId) {
        return attendanceService.checkOut(studentId);
    }

    // std view own attendance
    @GetMapping("/student/{studentId}")
    public List<Attendance> studentAttendance(@PathVariable Long studentId) {
        return attendanceService.getStudentAttendance(studentId);
    }

    // admin will be see the all stds attendance
    @GetMapping("/all")
    public List<Attendance> allAttendance() {
        return attendanceService.getAllAttendance();
    }
}
