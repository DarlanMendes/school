package com.example.school.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.school.entities.Classroom;

public interface ClassroomRepository extends JpaRepository<Classroom, UUID> {
    @Query(value = "SELECT * FROM tb_classroom ORDER BY name LIMIT :size OFFSET :offset", nativeQuery = true)
    List<Classroom> findPage(@Param("offset") int offset, @Param("size") int size);

    @Query(value = "SELECT COUNT(*) FROM tb_classroom", nativeQuery = true)
    long countAll();
}
