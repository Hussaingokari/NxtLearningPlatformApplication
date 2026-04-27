package com.coders.nextlearningplatform.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.coders.nextlearningplatform.Entity.Attendance;

public interface AttendanceRepository  extends JpaRepository<Attendance, Long>{

	 Optional<Attendance> findByStudentIdAndDate(Long studentId, LocalDate date);

	    List<Attendance> findByStudentId(Long studentId);
	
	
}
