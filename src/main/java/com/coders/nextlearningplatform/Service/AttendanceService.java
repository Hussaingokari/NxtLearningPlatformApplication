package com.coders.nextlearningplatform.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coders.nextlearningplatform.Entity.Attendance;
import com.coders.nextlearningplatform.Entity.User;
import com.coders.nextlearningplatform.Repository.AttendanceRepository;
import com.coders.nextlearningplatform.Repository.UserRepository;
import com.coders.nextlearningplatform.exception.StudentnotFoundException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AttendanceService {
	
	@Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private UserRepository userRepository;

    // std will be checkin the attendance
    public Attendance checkIn(Long studentId) {

        LocalDate today = LocalDate.now();

        // prevent double check-in
        attendanceRepository
            .findByStudentIdAndDate(studentId, today)
            .ifPresent(a -> {
                throw new RuntimeException("Already checked in today");
            });

        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new StudentnotFoundException("Student not found"));

        Attendance attendance = new Attendance();
        attendance.setStudent(student);
        attendance.setDate(today);
        attendance.setCheckInTime(LocalDateTime.now());

        return attendanceRepository.save(attendance);
    }

    // Student check-out
    public Attendance checkOut(Long studentId) {

        Attendance attendance = attendanceRepository
                .findByStudentIdAndDate(studentId, LocalDate.now())
                .orElseThrow(() -> new RuntimeException("Check-in first"));

        attendance.setCheckOutTime(LocalDateTime.now());
        return attendanceRepository.save(attendance);
    }

    // Student view own attendance
    public List<Attendance> getStudentAttendance(Long studentId) {
        return attendanceRepository.findByStudentId(studentId);
    }

    // Admin view all attendance
    public List<Attendance> getAllAttendance() {
        return attendanceRepository.findAll();
    }
	
}
