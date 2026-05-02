package com.example.demo.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.transaction.annotation.Transactional;
import com.example.demo.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Integer> {

    @Transactional
    @Modifying
    @Query("update Movie m set m.name=?1, m.status=?2 where m.id=?3")
    int updateMovie(String name, String status, int id);
}