package com.example.school.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.school.entities.Student;
@Repository
public interface StudentRepository extends JpaRepository<Student, UUID>{
    @Query(value = "SELECT * FROM tb_student ORDER BY name LIMIT :size OFFSET :offset", nativeQuery = true)
    List<Student> findPage(@Param("offset") int offset, @Param("size") int size);

    @Query(value = "SELECT COUNT(*) FROM tb_student", nativeQuery = true)
    long countAll();
    
}


